package abstractFactory.codec.client

import abstractFactory.codec.MediaCodecFactory

class MediaPipeLine(
    private val factory: MediaCodecFactory
) {
    private val encoder = factory.createEncoder()
    private val decoder = factory.createDecoder()

    fun transcode(frames: List<ByteArray>): List<ByteArray> {
        return frames.map { frame ->
            val packet = encoder.encode(frame)
            decoder.decode(packet)
        }
    }

    fun encode(frames: List<ByteArray>): List<ByteArray> {
        return frames.map { encoder.encode(it) }
    }
}