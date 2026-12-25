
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
      CertificationId = "a34b50e0-7ec2-4280-a768-96153c9ec495"
    }
  }
}

locals {
  public_key_filename  = "