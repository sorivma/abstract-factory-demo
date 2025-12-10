package abstractFactory

import abstractFactory.codec.config.CodecConfigurator
import abstractFactory.codec.config.SupportedCodec

fun main() {
    val frames = IntRange(1, 1000).map {
        "frame-$it".encodeToByteArray()
    }

    val h264 = CodecConfigurator.configure(SupportedCodec.H264)
    val vp9 = CodecConfigurator.configure(SupportedCodec.VP9)

    val transcodeH264 = h264.transcode(frames).map { String(it) }
    val encodeH264 = h264.encode(frames).map { it.toHexString() }
    println("== H.264 ==")
    println("encode")
    println(encodeH264.joinToString(", "))
    println("transcode")
    println(transcodeH264.joinToString(", "))

    println()

    val transcodeVP9 = vp9.transcode(frames).map { String(it) }
    val encodeVP9 = vp9.encode(frames).map { it.toHexString() }
    println("== VP9 ==")
    println("encode")
    println(encodeVP9.joinToString(", "))
    println("transcode")
    println(transcodeVP9.joinToString(", "))
}