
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
      CertificationId = "d46ae78b-e5b8-4a79-bfc5-929ffdbb842c"
    }
  }
}

locals {
  public_key_filename  = "