CREATE EXTENSION IF NOT EXISTS pgcrypto;
CREATE TABLE organizations (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 legal_name VARCHAR(200) NOT NULL,
 tax_id VARCHAR(14) NOT NULL UNIQUE,
 active BOOLEAN NOT NULL DEFAULT TRUE,
 created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE users (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 email VARCHAR(180) NOT NULL UNIQUE,
 password_hash VARCHAR(255) NOT NULL,
 active BOOLEAN NOT NULL DEFAULT TRUE,
 created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE organization_users (
 organization_id UUID NOT NULL REFERENCES organizations(id),
 user_id UUID NOT NULL REFERENCES users(id),
 role VARCHAR(40) NOT NULL,
 PRIMARY KEY(organization_id,user_id)
);
CREATE TABLE companies (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 organization_id UUID NOT NULL REFERENCES organizations(id),
 cnpj VARCHAR(14) NOT NULL,
 legal_name VARCHAR(200) NOT NULL,
 active BOOLEAN NOT NULL DEFAULT TRUE,
 created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
 CONSTRAINT uk_company_org_cnpj UNIQUE(organization_id,cnpj)
);
CREATE INDEX ix_companies_org ON companies(organization_id);
CREATE TABLE digital_certificates (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 company_id UUID NOT NULL REFERENCES companies(id),
 certificate_type VARCHAR(10) NOT NULL CHECK(certificate_type IN ('A1','A3')),
 storage_key VARCHAR(500),
 subject_dn VARCHAR(1000),
 serial_number VARCHAR(200),
 valid_from TIMESTAMPTZ,
 valid_until TIMESTAMPTZ,
 status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
 created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE sync_controls (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 company_id UUID NOT NULL REFERENCES companies(id),
 consultation_context VARCHAR(40) NOT NULL,
 api_version VARCHAR(20) NOT NULL,
 last_nsu VARCHAR(20) NOT NULL DEFAULT '0',
 updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),
 UNIQUE(company_id,consultation_context,api_version)
);
CREATE TABLE sync_jobs (
 id UUID PRIMARY KEY,
 company_id UUID NOT NULL REFERENCES companies(id),
 sync_type VARCHAR(30) NOT NULL,
 status VARCHAR(30) NOT NULL,
 started_at TIMESTAMPTZ,
 finished_at TIMESTAMPTZ,
 created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE nfse_documents (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 company_id UUID NOT NULL REFERENCES companies(id),
 access_key VARCHAR(60),
 nsu VARCHAR(20),
 document_type VARCHAR(30) NOT NULL,
 status VARCHAR(30) NOT NULL DEFAULT 'UNKNOWN',
 issue_date DATE,
 competence DATE,
 provider_tax_id VARCHAR(14),
 provider_name VARCHAR(250),
 taker_tax_id VARCHAR(14),
 taker_name VARCHAR(250),
 gross_amount NUMERIC(19,2),
 xml_storage_key VARCHAR(700),
 xml_sha256 VARCHAR(64),
 layout_version VARCHAR(30),
 raw_status VARCHAR(80),
 created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
 UNIQUE(company_id,access_key),
 UNIQUE(company_id,nsu)
);
CREATE INDEX ix_nfse_company_competence ON nfse_documents(company_id,competence);
CREATE INDEX ix_nfse_provider ON nfse_documents(provider_tax_id);
CREATE TABLE nfse_events (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 nfse_document_id UUID NOT NULL REFERENCES nfse_documents(id),
 event_type VARCHAR(80) NOT NULL,
 event_date TIMESTAMPTZ,
 protocol VARCHAR(100),
 xml_storage_key VARCHAR(700),
 created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE nfse_taxes (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 nfse_document_id UUID NOT NULL REFERENCES nfse_documents(id),
 tax_code VARCHAR(30) NOT NULL,
 base_amount NUMERIC(19,2),
 rate NUMERIC(12,6),
 amount NUMERIC(19,2),
 retained BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE TABLE sync_job_items (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 job_id UUID NOT NULL REFERENCES sync_jobs(id),
 nsu VARCHAR(20),
 status VARCHAR(30) NOT NULL,
 error_message TEXT,
 processed_at TIMESTAMPTZ
);
CREATE TABLE audit_logs (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 organization_id UUID REFERENCES organizations(id),
 user_id UUID REFERENCES users(id),
 action VARCHAR(120) NOT NULL,
 resource_type VARCHAR(100),
 resource_id VARCHAR(100),
 ip_address VARCHAR(64),
 details JSONB,
 created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
