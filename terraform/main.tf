
            # -------------------------------------------------------
# Specify the provider and access details
# -------------------------------------------------------
provider "aws" {
  region     = "us-east-2"
  access_key = var.aws_access_key
  secret_key = var.aws_secret_key

  default_tags {
    tags = {
      CreatedBy = "Harbormaster"
      Blueprint = "Spring Boot 4.0"
      DomainModel = "Banking Industry Domain Model"
      CertificationId = "0ff1ccec-7a18-4627-ab01-1d0db5defbd6"
    }
  }
}

locals {
  public_key_filename  = "