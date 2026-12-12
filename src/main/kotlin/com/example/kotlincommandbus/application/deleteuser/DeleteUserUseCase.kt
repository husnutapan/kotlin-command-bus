package com.example.kotlincommandbus.application.deleteuser

import com.example.kotlincommandbus.application.getuser.UserNotFoundException
import com.example.kotlincommandbus.config.Handler
import com.example.kotlincommandbus.config.Request
import com.example.kotlincommandbus.infra.port.UserPort
import org.springframework.stereotype.Component
import java.util.UUID

data class DeleteUserCommand(
    val id: UUID
) : Request<Unit>

@Component
class DeleteUserUseCase(
    private val userPort: UserPort
) : Handler<Unit, DeleteUserCommand> {

    override fun handle(request: DeleteUserCommand) {
        if (!userPort.deleteById(request.id)) throw UserNotFoundException(request.id)
    }
}
