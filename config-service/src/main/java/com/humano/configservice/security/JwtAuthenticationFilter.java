package com.humano.configservice.security;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.humano.ampojo.dto.ErrorResponseEntity;
import com.humano.ampojo.entity.Org;
import com.humano.ampojo.entity.User;
import com.humano.ampojo.enums.UserTypeEnum;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

	private static final ObjectMapper objectMapper = new ObjectMapper();

	@Autowired
	private UserDetailsService userDetailsService;
	@Autowired
	private JwtService jwtService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String authHeader = request.getHeader("Authorization");

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}

		final String token = authHeader.substring(7);
		try {
			String username = jwtService.extractUsername(token);
			UserTypeEnum userType = jwtService.extractEnumFromToken(token, "userType", UserTypeEnum.class);

			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

			if (username != null && authentication == null) {
				UserDetails userDetails = userDetailsService.loadUserByUsername(username);

				if (jwtService.isTokenValid(token, userDetails)) {
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,
							null, userDetails.getAuthorities());

					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(authToken);
					request.setAttribute(User.LOGIN_USER, userDetails);
					request.setAttribute(User.USER_TYPE, userType);

					// extract from token
					Long orgId = jwtService.extractAnyIdFromToken(token, "orgId");

					// extract from database
					Org orgDB = jwtService.fetchOrgById(orgId);

					request.setAttribute(User.USER_ORG, orgDB);

				}
			}

			// ✅ Only continue the chain if everything was successful
			filterChain.doFilter(request, response);

		} catch (JwtException ex) {
			Map<String, String> data = new HashMap<>();
			data.put("jwtError", ex.getClass().getSimpleName());
			data.put("message", ex.getMessage());

			logger.info("JwtException: {}", data);
			ErrorResponseEntity errorResponse = new ErrorResponseEntity(401, "UNAUTHORIZED");

			sendErrorResponse(response, errorResponse);
			return;
		} catch (Exception ex) {

			Throwable rootCause = ex;
			while (rootCause.getCause() != null) {
				rootCause = rootCause.getCause();
			}

			// Send structured JSON response using ErrorResponseEntity
			Map<String, String> data = new HashMap<>();
			data.put("error", rootCause.getClass().getSimpleName());
			data.put("message", ex.getMessage());

			ex.printStackTrace();
			logger.error("Unexpected exception in JwtAuthenticationFilter", ex);

			HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
			ErrorResponseEntity errorResponse = new ErrorResponseEntity(status.value(), status.name());
			errorResponse.setAdditionalData(data);
			sendErrorResponse(response, errorResponse);
			return;
		}
	}

	private void sendErrorResponse(HttpServletResponse response, ErrorResponseEntity errorResponse) throws IOException {
		Integer errorCode = errorResponse.getErrorCode();
		int statusCode = (errorCode != null) ? errorCode : HttpServletResponse.SC_INTERNAL_SERVER_ERROR;

		response.setStatus(statusCode);
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		String json = objectMapper.writeValueAsString(errorResponse);
		response.getWriter().write(json);

	}

}
