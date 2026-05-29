package backendsolution

class UrlMappings {

    static mappings = {

        "/api/login"(controller: "auth") {
            action = [POST: "login"]
        }

        "/api/funcionarios"(controller: "funcionario") {
            method = "GET"
            action = "index"
        }

        "/api/funcionarios"(controller: "funcionario") {
            method = "POST"
            action = "save"
        }

        "/api/funcionarios/$id"(controller: "funcionario") {
            method = "GET"
            action = "show"
        }

        "/api/funcionarios/$id"(controller: "funcionario") {
            method = "PUT"
            action = "update"
        }

        "/api/funcionarios/$id"(controller: "funcionario") {
            method = "DELETE"
            action = "delete"
        }

        "/"(view: "/index")

        "500"(view: '/error')
        "404"(view: '/notFound')
    }
}