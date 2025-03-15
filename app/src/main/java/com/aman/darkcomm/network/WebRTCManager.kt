package com.aman.darkcomm.network

import android.content.Context
import android.util.Log
import org.webrtc.*

object WebRTCInitializer {
    private var isInitialized = false

    fun initializeIfNeeded(context: Context) {
        if (!isInitialized) {
            PeerConnectionFactory.initialize(
                PeerConnectionFactory.InitializationOptions.builder(context)
                    .setEnableInternalTracer(true)
                    .createInitializationOptions()
            )
            isInitialized = true
        }
    }
}

class WebRTCManager(context: Context) {
    private val peerConnectionFactory: PeerConnectionFactory

    init {
        // ✅ Fix: Ensure WebRTC is initialized only once
        WebRTCInitializer.initializeIfNeeded(context)

        val options = PeerConnectionFactory.Options()
        peerConnectionFactory = PeerConnectionFactory.builder()
            .setOptions(options)
            .createPeerConnectionFactory()
    }

    fun createPeerConnection(
        iceServers: List<PeerConnection.IceServer>,
        observer: PeerConnection.Observer
    ): PeerConnection? {
        val rtcConfig = PeerConnection.RTCConfiguration(iceServers)
        return peerConnectionFactory.createPeerConnection(rtcConfig, observer)
    }

    fun initiateConnection(remoteUserId: String) {
        Log.i("WebRTC", "Initiating connection with user: $remoteUserId")

        // Example ICE server (adjust if needed)
        val iceServers = listOf(
            PeerConnection.IceServer.builder("stun:stun.l.google.com:19302").createIceServer()
        )

        val peerConnection = createPeerConnection(iceServers, object : PeerConnection.Observer {
            override fun onIceCandidate(candidate: IceCandidate?) {
                Log.i("WebRTC", "New ICE Candidate: ${candidate?.sdpMid} - ${candidate?.sdp}")
            }

            override fun onIceConnectionChange(newState: PeerConnection.IceConnectionState?) {
                Log.i("WebRTC", "ICE Connection State Changed: $newState")
            }

            override fun onIceConnectionReceivingChange(receiving: Boolean) {
                Log.i("WebRTC", "ICE Connection Receiving Changed: $receiving")
            }

            override fun onSignalingChange(newState: PeerConnection.SignalingState?) {}
            override fun onIceCandidatesRemoved(candidates: Array<out IceCandidate>?) {}
            override fun onIceGatheringChange(newState: PeerConnection.IceGatheringState?) {}
            override fun onAddStream(stream: MediaStream?) {}
            override fun onRemoveStream(stream: MediaStream?) {}
            override fun onDataChannel(dataChannel: DataChannel?) {}
            override fun onRenegotiationNeeded() {}
            override fun onAddTrack(receiver: RtpReceiver?, streams: Array<out MediaStream>?) {}
        })

        if (peerConnection == null) {
            Log.e("WebRTC", "Failed to create PeerConnection")
            return
        }

        Log.i("WebRTC", "PeerConnection created successfully!")
    }


}
