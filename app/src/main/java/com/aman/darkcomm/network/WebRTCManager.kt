package com.aman.darkcomm.network

import android.content.Context
import org.webrtc.*

class WebRTCManager(context: Context) {

    private var peerConnectionFactory: PeerConnectionFactory
    private var peerConnection: PeerConnection? = null
    private var dataChannel: DataChannel? = null

    init {
        val initializationOptions = PeerConnectionFactory.InitializationOptions.builder(context)
            .setEnableInternalTracer(true)
            .createInitializationOptions()

        PeerConnectionFactory.initialize(initializationOptions)

        peerConnectionFactory = PeerConnectionFactory.builder()
            .setOptions(PeerConnectionFactory.Options())
            .createPeerConnectionFactory()
    }

    fun createConnection(): PeerConnection? {
        val iceServers = listOf(
            PeerConnection.IceServer.builder("stun:stun.l.google.com:19302").createIceServer()
        )

        val rtcConfig = PeerConnection.RTCConfiguration(iceServers)
        peerConnection = peerConnectionFactory.createPeerConnection(rtcConfig, object : PeerConnection.Observer {

            override fun onIceCandidate(iceCandidate: IceCandidate) {
                // Handle new IceCandidate
            }

            override fun onDataChannel(dc: DataChannel) {
                dataChannel = dc
                dataChannel?.registerObserver(object : DataChannel.Observer {
                    override fun onBufferedAmountChange(previousAmount: Long) {}

                    override fun onStateChange() {}

                    override fun onMessage(buffer: DataChannel.Buffer) {
                        // Handle incoming message
                    }
                })
            }

            override fun onIceConnectionChange(state: PeerConnection.IceConnectionState) {}

            override fun onIceConnectionReceivingChange(receiving: Boolean) {}

            override fun onIceGatheringChange(state: PeerConnection.IceGatheringState) {}

            override fun onSignalingChange(state: PeerConnection.SignalingState) {}

            override fun onIceCandidatesRemoved(candidates: Array<IceCandidate>) {}

            override fun onRenegotiationNeeded() {
                // Handle renegotiation
            }

            override fun onAddStream(stream: MediaStream) {}

            override fun onRemoveStream(stream: MediaStream) {}

            override fun onAddTrack(receiver: RtpReceiver, mediaStreams: Array<MediaStream>) {}
        })

        return peerConnection
    }
}



//package com.aman.darkcomm.network
//
//import android.content.Context
//import org.webrtc.*
//
//class WebRTCManager(context: Context) {
//    private val peerConnectionFactory: PeerConnectionFactory
//    private var peerConnection: PeerConnection? = null
//    private val iceServers = listOf(
//        PeerConnection.IceServer.builder("stun:stun.l.google.com:19302").createIceServer()
//    )
//
//    init {
//        val options = PeerConnectionFactory.InitializationOptions.builder(context).createInitializationOptions()
//        PeerConnectionFactory.initialize(options)
//        peerConnectionFactory = PeerConnectionFactory.builder().createPeerConnectionFactory()
//    }
//
//    fun createConnection(): PeerConnection {
//        peerConnection = peerConnectionFactory.createPeerConnection(iceServers, object : PeerConnection.Observer {
//            override fun onIceCandidate(candidate: IceCandidate) {}
//
//            override fun onIceCandidatesRemoved(candidates: Array<out IceCandidate>) {}
//
//            override fun onIceConnectionChange(newState: PeerConnection.IceConnectionState) {}
//
//            override fun onSignalingChange(newState: PeerConnection.SignalingState) {}
//
//            override fun onIceConnectionReceivingChange(receiving: Boolean) {}
//
//            override fun onIceGatheringChange(newState: PeerConnection.IceGatheringState) {}
//
//            override fun onAddStream(stream: MediaStream) {}
//
//            override fun onRemoveStream(stream: MediaStream) {}
//
//            override fun onRenegotiationNeeded() {}
//
//            override fun onAddTrack(receiver: RtpReceiver, mediaStreams: Array<out MediaStream>) {}
//
//            override fun onDataChannel(channel: DataChannel) {} // ✅ Implemented required method
//        })
//        return peerConnection!!
//    }
//
//    fun closeConnection() {
//        peerConnection?.close()
//    }
//}
