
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
      CertificationId = "e22a0b6c-71ba-4222-8d74-f7df27ef655c"
    }
  }
}

locals {
  public_key_filename  = "