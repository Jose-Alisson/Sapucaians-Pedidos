package br.sapucaians.detail;

import br.sapucaians.model.Account;
import br.sapucaians.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetailsService;

@Service
public class AccountDetailService implements UserDetailsService {
    @Autowired
    private AccountRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username)  {
        Account account = repository.findByUser(username).orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
        return new AccountDetail(account);
    }
}
