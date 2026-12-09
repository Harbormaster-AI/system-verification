resource "kubernetes_replication_controller" "app-master" {
    metadata {
        name = "app-master"
    }

    spec {
        replicas = 1

        selector = {
            app  = "insuranceongolang"
        }

        template {

            metadata {
                labels = {
                    app  = "insuranceongolang"
                }
            }

            spec {
                container {
                    image = "mysql:latest"
                    name  = "db-container"

                    port {
                        container_port = 3306
                    }

                    resources {
                        requests = {
                            cpu    = "100m"
                            memory = "100Mi"
                        }
                    }
                }
                container {
                    image = "theharbormaster/insurance-on-golang:latest"
                    name  = "app-container"

                    port {
                        container_port = 8088
                    }
      MYSQL_USER: root
      MYSQL_PASSWORD: letmein2
      MYSQL_ALLOW_EMPTY_PASSWORD: yes
      MYSQL_ROOT_PASSWORD:  letmein2
      MYSQL_DATABASE: appDB
                    resources {
                        requests = {
                            cpu    = "100m"
                            memory = "100Mi"
                        }
                    }
                }
            }
        }

    }
}