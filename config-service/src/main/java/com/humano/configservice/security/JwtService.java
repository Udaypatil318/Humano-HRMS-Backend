package com.humano.configservice.security;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.humano.ampojo.entity.Department;
import com.humano.ampojo.entity.Org;
import com.humano.configservice.exceptions.DataValidationException;
import com.humano.configservice.repository.DepartmentRepo;
import com.humano.configservice.repository.OrgRepo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private String secretKey = null;

	private OrgRepo orgRepository;
	private DepartmentRepo departmentRepository;

	public JwtService(OrgRepo orgRepository, DepartmentRepo departmentRepository) {
		this.orgRepository = orgRepository;
		this.departmentRepository = departmentRepository;
	}

	public String getSecretKey() {
		return secretKey = "017e279f8da3ed1d3058214d0a5805826f07eebbd503891ed44521694a65c434ad9a3da9983e67f4ed0f0ab5a339959624545653177d28e3776815be9ea4fc5b80d22dbdc7f7613e04a24d7b55a06130a7032be55de1c7440bf4055b0ccffbac822ee42b94895208b5d92089c8038bbe8117ecd655f6c8490168d1b02f7efc28ab2a900b5e14d27c955fa3cf3438a96de08465d89209805a3b80a894208f9c45768545bb19496a74fca49798470fc1742f4032cc6b4af6442a5e1df81eae713cbb7d0a4043e1fb59a86356d8704a141d703e74258afe6d97c400172e584eafcc976a4e4b85b5e71635d235066a065bd4e1709dd12075058f0571c2b6cbe78ea0";
	}

	private SecretKey generateKey() {
		byte[] decode = Decoders.BASE64.decode(getSecretKey());

		return Keys.hmacShaKeyFor(decode);
	}

	public String generateToken(String username) {

		Map<String, Object> claims = new HashMap<>();

		return Jwts.builder().claims().add(claims).subject(username).issuer("nikhil")
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + 8 * 60 * 60 * 1000)).and().signWith(generateKey())
				.compact();
	}

	public String extractUsername(String token) {

		return extractClaims(token, Claims::getSubject);
	}

	private <T> T extractClaims(String token, Function<Claims, T> claimResolver) {

		Claims claims = extractClaims(token);

		return claimResolver.apply(claims);
	}

	private Claims extractClaims(String token) {

		return Jwts.parser().verifyWith(generateKey()).build().parseSignedClaims(token).getPayload();

	}

	public Boolean isTokenValid(String token, UserDetails userDetails) {
		final String username = extractUsername(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}

	private Boolean isTokenExpired(String token) {

		return extractExpiration(token).before(new Date(System.currentTimeMillis()));
	}

	private Date extractExpiration(String token) {
		return extractClaims(token, Claims::getExpiration);
	}

	public Long extractAnyIdFromToken(String token, String attributeName) {
		Claims claims = extractClaims(token);
		Object orgIdObj = claims.get(attributeName);

		if (orgIdObj instanceof Integer) {
			return ((Integer) orgIdObj).longValue();
		} else if (orgIdObj instanceof Long) {
			return (Long) orgIdObj;
		} else if (orgIdObj instanceof String) {
			try {
				return Long.parseLong((String) orgIdObj);
			} catch (NumberFormatException e) {
				throw new IllegalArgumentException("Invalid " + attributeName + " format in token", e);
			}
		}

		throw new IllegalArgumentException(attributeName + " claim not found or has unexpected type: " + orgIdObj);
	}

	public <E extends Enum<E>> E extractEnumFromToken(String token, String attributeName, Class<E> enumClass) {
		Claims claims = extractClaims(token);
		Object enumValueObj = claims.get(attributeName);

		if (enumValueObj instanceof String enumValueStr) {
			try {
				return Enum.valueOf(enumClass, enumValueStr.toUpperCase());
			} catch (IllegalArgumentException e) {
				throw new IllegalArgumentException("Invalid enum value for " + attributeName + ": " + enumValueStr, e);
			}
		}

		throw new IllegalArgumentException(attributeName + " claim not found or not a String: " + enumValueObj);
	}

	public Org fetchOrgById(Long orgId) {
		Optional<Org> orgOptional = orgRepository.findById(orgId);
		if (orgOptional.isEmpty()) {
			throw new DataValidationException("Org not available.");
		}
		return orgOptional.get();
	}

	public Department fetchDepartmentByIdNotDeleted(Long id) {
		Optional<Department> departmentOptional = departmentRepository.findByIdAndIsDeleted(id, false);
		if (departmentOptional.isEmpty()) {
			throw new DataValidationException("Department not available.");
		}
		return departmentOptional.get();
	}

}
