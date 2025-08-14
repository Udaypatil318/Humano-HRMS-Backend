package com.humano.configservice.security;

//@Component
//public class UserDetailServiceImpl implements UserDetailsService{
//	@Autowired
//	private UserRepo userRepository;
//
//	@Override
//	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//
//		Optional<User> userOptional = userRepository.findByMobile(username);
//		if (userOptional.isEmpty()) {
//			System.out.println("User not found.");
//			throw new UsernameNotFoundException("User not found.");
//		}
//
//		return (UserDetails) userOptional.get();
//	}
//}
