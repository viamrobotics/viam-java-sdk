package com.viam.sdk.core.component.encoder

import com.viam.common.v1.Common
import com.viam.component.encoder.v1.Encoder.*
import com.viam.component.encoder.v1.EncoderServiceGrpc
import com.viam.sdk.core.resource.ResourceManager
import com.viam.sdk.core.resource.ResourceRPCService
import io.grpc.stub.StreamObserver
import java.util.*

internal class EncoderRPCService(private val manager: ResourceManager) : EncoderServiceGrpc.EncoderServiceImplBase(),
    ResourceRPCService<EncoderApi> {

    override fun resetPosition(
        request: ResetPositionRequest,
        responseObserver: StreamObserver<ResetPositionResponse>
    ) {
        val encoder = getResource(Encoder.named(request.name))
        encoder.resetPosition(request.extra)
        responseObserver.onNext(ResetPositionResponse.newBuilder().build())
        responseObserver.onCompleted()
    }

    override fun getPosition(request: GetPositionRequest, responseObserver: StreamObserver<GetPositionResponse>) {
        val encoder = getResource(Encoder.named(request.name))
        val position: Pair<Float, PositionType> = if (request.hasPositionType())
            encoder.getPosition(request.positionType, request.extra)
        else
            encoder.getPosition(null, request.extra)
        responseObserver.onNext(
            GetPositionResponse.newBuilder().setPositionType(position.second).setValue(position.first).build()
        )
        responseObserver.onCompleted()
    }

    override fun getProperties(
        request: GetPropertiesRequest,
        responseObserver: StreamObserver<GetPropertiesResponse>
    ) {
        val encoder = getResource(Encoder.named(request.name))
        val properties = encoder.getProperties(request.extra)
        responseObserver.onNext(
            GetPropertiesResponse.newBuilder().setTicksCountSupported(properties.ticksCountSupported)
                .setAngleDegreesSupported(properties.angleDegreesSupported).build()
        )
        responseObserver.onCompleted()
    }

    override fun doCommand(
        request: Common.DoCommandRequest, responseObserver: StreamObserver<Common.DoCommandResponse>
    ) {
        val encoder = getResource(Encoder.named(request.name))
        val result = encoder.doCommand(request.command.fieldsMap)
        responseObserver.onNext(Common.DoCommandResponse.newBuilder().setResult(result).build())
        responseObserver.onCompleted()
    }

    override fun getGeometries(
        request: Common.GetGeometriesRequest, responseObserver: StreamObserver<Common.GetGeometriesResponse>
    ) {
        val encoder = getResource(Encoder.named(request.name))
        val result = encoder.getGeometries(Optional.of(request.extra))
        responseObserver.onNext(Common.GetGeometriesResponse.newBuilder().addAllGeometries(result).build())
        responseObserver.onCompleted()
    }

    override fun getResourceClass(): Class<EncoderApi> {
        return EncoderApi::class.java
    }

    override fun getManager(): ResourceManager {
        return this.manager
    }
}