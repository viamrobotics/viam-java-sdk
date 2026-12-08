package com.viam.sdk.core.component.button

import com.viam.common.v1.Common.*
import com.viam.component.button.v1.Button.*
import com.viam.component.button.v1.ButtonServiceGrpc
import com.viam.sdk.core.resource.ResourceManager
import com.viam.sdk.core.resource.ResourceRPCService
import io.grpc.stub.StreamObserver

internal class ButtonRPCService(private val manager: ResourceManager) : ButtonServiceGrpc.ButtonServiceImplBase(),
    ResourceRPCService<ButtonApi> {
    
    override fun push(
        request: PushRequest,
        responseObserver: StreamObserver<PushResponse>
    ) {
        val button = getResource(Button.named(request.name))
        button.push(request.extra)
        responseObserver.onNext(PushResponse.newBuilder().build())
        responseObserver.onCompleted()
    }

    override fun doCommand(
        request: DoCommandRequest, responseObserver: StreamObserver<DoCommandResponse>
    ) {
        val button = getResource(Button.named(request.name))
        val result = button.doCommand(request.command.fieldsMap)
        responseObserver.onNext(DoCommandResponse.newBuilder().setResult(result).build())
        responseObserver.onCompleted()
    }

    override fun getResourceClass(): Class<ButtonApi> {
        return ButtonApi::class.java
    }

    override fun getManager(): ResourceManager {
        return this.manager
    }
}
