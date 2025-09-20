package pl.blaszak.WebFluxDemo

import java.net.URL
import org.jsoup.Jsoup

class ContentService {

    fun getContent() = fetchWwwContentLines("https://sasana.wdfiles.com/local--files/dlaczego-czynimy-zlo/zuo.txt")
        /*listOf(
        "Blaszak",
        "Blaszak is king",
        "Blaszak is king of animals",
        "Blaszak super star"
    )*/

    private fun fetchWwwContentLines(urlPath: String): List<String> {
        val inputStream = URL(urlPath).openStream()
        // Force windows-1250 decoding for Polish text
        val doc = Jsoup.parse(inputStream, "windows-1250", urlPath)
        doc.select("script, style, noscript").remove()
        val text = doc.body().text()
        return text.split(Regex("\\d+\\s\\d{2}:\\d{2}:\\d{2},\\d{3}\\s-->\\s\\d{2}:\\d{2}:\\d{2},\\d{3}")).filter { it.isNotEmpty() }.map { it.trim() }
    }
}