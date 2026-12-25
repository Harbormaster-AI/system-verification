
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
      CertificationId = "db1add67-46ec-4291-9546-8c7104ef8b3c"
    }
  }
}

locals {
  public_key_filename  = "