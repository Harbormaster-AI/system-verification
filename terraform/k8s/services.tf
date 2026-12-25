
resource "kubernetes_service" "app-master" {
    metadata {
        name = "app-master"
    }

    spec {
        selector = {
          app  = "bankingonspring40"
        }
        port {
            name        = "http"
            port        = 80
            target_port = 8080
        }

