
package br.com.nfseflip.modules.company.service;

import br.com.nfseflip.modules.company.entity.CompanyEntity;
import br.com.nfseflip.modules.company.repository.CompanyRepository;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;
import java.util.UUID;

@Service
public class CompanyService {

    private final CompanyRepository companies;
    private final JdbcTemplate jdbc;

    public CompanyService(
            CompanyRepository companies,
            JdbcTemplate jdbc) {
        this.companies = companies;
        this.jdbc = jdbc;
    }

    public CompanyEntity create(
            UUID organizationId,
            String cnpj,
            String legalName,
            String userEmail) {

        String normalizedCnpj = normalizeCnpj(cnpj);

        if (!normalizedCnpj.matches("[A-Z0-9]{12}[0-9]{2}")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "CNPJ deve possuir 14 caracteres válidos."
            );
        }

        Boolean organizationExists = jdbc.queryForObject(
                "SELECT EXISTS (SELECT 1 FROM organizations WHERE id = ?)",
                Boolean.class,
                organizationId
        );

        if (!Boolean.TRUE.equals(organizationExists)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Organização não encontrada."
            );
        }

        Boolean belongsToOrganization = jdbc.queryForObject(
                """
                SELECT EXISTS (
                    SELECT 1
                    FROM organization_users ou
                    JOIN users u ON u.id = ou.user_id
                    WHERE ou.organization_id = ?
                      AND LOWER(u.email) = LOWER(?)
                      AND u.active = TRUE
                )
                """,
                Boolean.class,
                organizationId,
                userEmail
        );

        if (!Boolean.TRUE.equals(belongsToOrganization)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Usuário não possui vínculo com esta organização."
            );
        }

        if (companies.existsByOrganizationIdAndCnpj(
                organizationId, normalizedCnpj)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe uma empresa com este CNPJ nesta organização."
            );
        }

        CompanyEntity company = new CompanyEntity(
                organizationId,
                normalizedCnpj,
                legalName.trim()
        );

        try {
            return companies.save(company);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Não foi possível cadastrar: empresa duplicada ou dados inválidos."
            );
        }
    }

    private String normalizeCnpj(String cnpj) {
        return cnpj
                .replaceAll("[./\\-\\s]", "")
                .toUpperCase(Locale.ROOT);
    }
}
