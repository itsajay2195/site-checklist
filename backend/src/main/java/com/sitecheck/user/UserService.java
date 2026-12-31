
package com.sitecheck.user;

import java.util.Optional;

import java.util.List;
import java.util.UUID;

import com.sitecheck.company.Company;
import com.sitecheck.company.CompanyRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final CompanyRepository companyRepository;
	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, CompanyRepository companyRepository,
			PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.companyRepository = companyRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public User create(UUID companyId, CreateUserRequest request) {
		Company company = companyRepository.findById(companyId)
				.filter(c -> !c.isDeleted())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));

		String email = request.email().trim();
		if (userRepository.existsByEmailIgnoreCase(email)) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
		}

		String passwordHash = passwordEncoder.encode(request.password());
		User user = new User(company, request.name().trim(), email, passwordHash, request.role());
		return userRepository.save(user);
	}

	@Transactional(readOnly = true)
	public List<User> list(UUID companyId) {
		return userRepository.findByCompany_IdAndDeletedAtIsNull(companyId);
	}

	public Optional<User> findByEmail(String email) {
    return userRepository.findByEmailIgnoreCaseAndDeletedAtIsNull(email);
}
}