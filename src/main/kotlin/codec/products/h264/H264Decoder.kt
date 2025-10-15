package codec.products.h264

import codec.products.Decoder
import codec.products.h264.const.H264
import codec.products.util.EncodingUtils
import kotlin.experimental.inv

internal class H264Decoder: Decoder {
    override fun decode(packet: ByteArray): ByteArray {
        EncodingUtils.assertPrefix(
            prefix = H264.PREFIX,
            packet = packet,
            codec = H264.CODEC
        )

        val body = packet.copyOfRange(H264.PREFIX.size, packet.size)
        return body.map { it.inv() }.toByteArray()
    }
}