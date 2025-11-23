package br.sapucaians.services;

import br.sapucaians.detail.AccountDetail;
import br.sapucaians.dto.AccountDTO;
import br.sapucaians.jwt.JwtService;
import br.sapucaians.model.Account;
import br.sapucaians.repository.AccountRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {


    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AccountRepository repository;

    private ModelMapper mapper = new ModelMapper();

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AccountDTO create(Account account) {
        account.setPassword(encoder.encode(account.getPassword()));
        account.setRole("user");
        return mapper.map(repository.save(account), AccountDTO.class);
    }

    public AccountDTO updateMe(Account account) {
        Optional<Account> acc = repository.findById(repository.getIdByUserName((String) SecurityContextHolder.getContext().getAuthentication().getPrincipal()));

        if (acc.isPresent()) {
            Account account_ = Account.builder().
                    id(acc.get().getId())
                    .username(acc.get().getUsername())
                    .password(encoder.encode(account.getPassword()))
                    .role(account.getRole())
                    .authorities(acc.get().getAuthorities())
                    .build();

            return mapper.map(repository.save(account_), AccountDTO.class);
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado!");
    }

    public AccountDTO update(Long id, Account account) {
        Optional<Account> acc = repository.findById(id);

        if (acc.isPresent()) {
            Account account_ = Account.builder().
                    id(id)
                    .username(account.getUsername())
                    .password(encoder.encode(account.getPassword()))
                    .role(account.getRole())
                    .authorities(account.getAuthorities())
                    .build();

            return mapper.map(repository.save(account_), AccountDTO.class);
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário com ID: %s não encontrado!".formatted(id));
    }

    public void deleteMe() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        delete(repository.getIdByUserName((String) authentication.getPrincipal()));
    }

    public void delete(Long id) {
        Optional<Account> acc = repository.findById(id);

        if (acc.isPresent()) {
            repository.deleteById(id);
            return;
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário com ID: %s não encontrado!".formatted(id));
    }

    public AccountDTO getMe() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return getById(repository.getIdByUserName((String) authentication.getPrincipal()));
    }

    public AccountDTO getById(Long id) {
        Optional<Account> acc = repository.findById(id);

        if (acc.isPresent()) {
            return mapper.map(acc.get(), AccountDTO.class);
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário com ID: %s não encontrado!".formatted(id));
    }

    public List<AccountDTO> getAll() {
        return repository.findAll().stream().map(acc -> mapper.map(acc, AccountDTO.class)).toList();
    }

    public String login(String user, String password, boolean willExpire) {
        Optional<Account> acc = repository.findByUser(user);

        if (acc.isPresent()) {

            var authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user, password)
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            AccountDetail userDetails = (AccountDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            return jwtService.generateToken(userDetails, willExpire);
        } else {
            throw new UsernameNotFoundException("Usuário não encontrado");
        }
    }

    public boolean hasAuthority(String authorityName) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            return auth.getAuthorities().stream()
                    .anyMatch(granted -> granted.getAuthority().equals(authorityName));
        }
        return false;
    }
}
