package com.birhane.medihaft.data

import com.birhane.medihaft.model.Book
import com.birhane.medihaft.model.HistoryEntry
import com.birhane.medihaft.model.BookmarkEntry

/**
 * Static sample data for the Home Screen scaffold.
 * Replace with repository / Room queries in production.
 */
object SampleBooks {

    val featured = Book(
        id              = 0,
        title           = "ፍቅር እስከ መቃብር",
        author          = "በሐዲስ ዓለማየሁ",
        category        = "ልቦለድ",
        coverColor      = 0xFF2E4033,
        coverResId      = com.birhane.medihaft.R.drawable.fikir_cover,
        pageCount       = 542,
        publicationYear = 1958,
        authorBio       = "ሐዲስ ዓለማየሁ (፲፱፻ – ፲፱፻፹፭) ታላቂ ኢትዮጵያዊ ደራሲና ፖለቲከኛ ናቸው። \"ፍቅር " +
                          "እስከ መቃብር\" የተሰኘው ልቦለዳቸው በኢትዮጵያ ስነ ጽሁፍ ውስጥ ልዩ ቦታ ሲይዝ በኢትዮጵያ ስነ " +
                          "ጽሁፍ ከፍተኛ ደረጃ ላይ ይገኛሉ።",
        summary         = "ይህ ልቦለድ ፍቅርና ሞትን፣ ሀዘንና ደስታን፣ ፍርሃትና ድፍረትን አጣምሮ የሚያስቃኝ ምጡቅ " +
                          "ሥራ ነው። መፅሐፉ ከ፲፱፻፶ ዓ.ም. ጀምሮ ብዙ ትውልዶችን ያነቃቃ ሲሆን ዛሬም ድረስ " +
                          "የኢትዮጵያ ሥነ ጽሑፍ ታላቅ ውርስ ተደርጎ ይቆጠራል።",
        content         = "ይህ መጽሐፍ አዲስ አበባ በታተመበት ጊዜ ተቀማጭነቴ እንግሊዝ አገር ስለነበረ አብሮ አደጌና ወዳጄ አቶ መሀሪ ካሳ የዕረፍት ጊዜያቸውን ሁሉ ለኔ ሰጥተው በቅርብ ባይከታተሉልኝ ኖሮ በፈለግሁት ሁኔታና ጊዜ ታትሞ ለመውጣት አይችልም ነበር። ስለዚህ አቶ መሀሪ ላደረጉልኝ ውለታ ምስጋናዬ ወሰን የለውም። በልማዱ የልብ ወለድ ድርሰት ደራሲዎች ከፍ ወይም ዝቅ ብለው የሚገመቱት ለድርሰታቸው የሚፈጥሩት ታሪክ ለአንባቢዎች በሚሰጠው ትምህርትና ታሪኩን በጥሩ አጻጻፍ አስጊጦ ለማቅረብ ባላቸው ችሎታ ነው። በዚህ በኩል የሐዲስ ዓለማየሁ ችሎታ በኢትዮጵያ ሥነ ጽሑፍ ውስጥ ትልቅ ቦታ አለው። ታሪኩ የሚጀምረው በወሎ ክፍለ ሀገር በጐጃም አዋሳኝ በሆነችው በመንዝ አውራጃ ውስጥ ነው። ፊታውራሪ መሰሸ የሚባሉ ታዋቂ ባላባት በነበሩበት ዘመን... ሰብለ ወንጌልና በዛብህ የተገናኙበት ያ ታላቅ የፍቅር ታሪክ..."
    )

    val all = listOf(
        Book(
            id              = 1,
            title           = "ኦሮማይ",
            author          = "በዓሉ ግርማ",
            category        = "ልቦለድ",
            coverColor      = 0xFF3B3228,
            coverResId      = com.birhane.medihaft.R.drawable.oromay_cover,
            pageCount       = 394,
            publicationYear = 1983,
            authorBio       = "በዓሉ ግርማ ታዋቂ ኢትዮጵያዊ ደራሲ ሲሆን በርካታ ሥነ ጽሑፍ ሥራዎችን ለአፍሪካ አበርክቷል።",
            summary         = "ኦሮማይ ስለ ደርግ አብዮት ዘመን የሚያወሳ ጥልቅ ታሪካዊ ልቦለድ ነው።",
            content         = "ሐቅን ለማሳወቅ ራሱን አሳልፎ ለመታሠር፣ ለመሰቃየት፣ ለሞት የበቃ፤ ልጆቼን ቤተሰቤን ሳይል ታፍኖ ወጥቶ የቀረውን ተወዳጅ ደራሲ ባለቤቴን በጣም አከብረዋለሁ፣ አደንቀዋለሁም። ዘጠኝ ዓመት ያስቆጠረ ቢሆንም እውነት ጊዜዋን ጠብቃ እነሆ ዛሬ የህይወት መስዋዕት የተከፈለበት ይህ መጽሐፍ ለመታተም በቅቷል። ይህ የጸጋዬ ኃይለማርያም ቁንጽል ታሪክ ነው። ጸጋዬ ኃይለማርያም ማነው? አትቸኩል። በዚህ ዓለም ምን የሚያስቸኩል ነገር አለ? ባይቸኩሉም ሕይወት ራሷ አጭር ናት። ታሪኩን ራስህ ትደርስበታለህ። ሰኞ ማለዳ። ታኅሣሥ 19 ቀን 1974 ብርዳማና ጭጋጋም ጧት። ያው እንደ ፈረደብኝ ዘግይቼ ነበር የነቃሁት።"
        ),
        Book(
            id              = 2,
            title           = "የቀይ ኮከብ ጥሪ",
            author          = "ዳኛቸው ወርቁ",
            category        = "ልቦለድ",
            coverColor      = 0xFF5C3D2E,
            pageCount       = 312,
            publicationYear = 1975,
            authorBio       = "ዳኛቸው ወርቁ ሥነ ጽሑፍን ከፖለቲካ ጋር አዋህዶ ምጡቅ ሥራዎችን ያበረከቱ ደራሲ ናቸው።",
            summary         = "ይህ ልቦለድ በኢትዮጵያ ሕዝብ ላይ ስለደረሰው ያልተነገሩ ታሪኮች የሚናገር ጥልቅ ሥራ ነው።",
        ),
        Book(
            id              = 3,
            title           = "ሰመመን",
            author          = "ስዩም ንጋቱ",
            category        = "ልቦለድ",
            coverColor      = 0xFF2A2520,
            pageCount       = 280,
            publicationYear = 1990,
            authorBio       = "ስዩም ንጋቱ ዘመናዊ ኢትዮጵያዊ ደራሲ ሲሆን ሰቺ ዳሳቷ ሥነ ጽሑፍ ይታወቃሉ።",
            summary         = "ሰመመን ስለ አንድ ወጣት ስለሚያልፍበት ፈተናና ስለ ፍቅር ሕይወት የሚናገር ልቦለድ ነው።",
        ),
        Book(
            id              = 4,
            title           = "ተረት ተረት",
            author          = "የልጆች ምክር",
            category        = "ታሪክ",
            coverColor      = 0xFF4A4038,
            pageCount       = 180,
            publicationYear = 2000,
            authorBio       = "ኢትዮጵያዊ ባህላዊ ተረቶችን ሰብስቦ ለልጆች ቀረቧቸው።",
            summary         = "ለልጆች የተዘጋጀ ባህላዊ ኢትዮጵያዊ ተረቶች ስብስብ።",
        ),
        Book(
            id              = 5,
            title           = "ከአድማስ ባሻገር",
            author          = "በዓሉ ግርማ",
            category        = "ልቦለድ",
            coverColor      = 0xFF3A2F25,
            coverResId      = com.birhane.medihaft.R.drawable.ke_admas_cover,
            pageCount       = 356,
            publicationYear = 1980,
            authorBio       = "በዓሉ ግርማ ታዋቂ ኢትዮጵያዊ ደራሲ ሲሆን በርካታ ሥነ ጽሑፍ ሥራዎችን ለአፍሪካ አበርክቷል።",
            summary         = "ከአድማስ ባሻገር ስለ ጀብደኝነትና ስለ ሀገር ፍቅር የሚናገር ኃይለኛ ልቦለድ ነው።",
            content         = "ቤቱን የዝምታ አዘቅት ውጦታል። ከዚያ ዝምታ በዝምታ የሚመነጨው የሙዚቃ ቃና መጨረሻ የለውም። ነፍስን በሀሴት ሊያወራጭ አእምሮን ኮርኩሮ ሀሳብን በስልት ሊያስደንስ ይችላል። አበራ ወር በዚያ መጨረሻ በሌለው ዝምታ ተውጦ ሙሉ የሌሊት ልብሱን ለብሶ እንደልማዱ የጣት ጥፍሩን በጥርሱ እየከረከመ ወዲህና ወዲያ በመንጐራደድ ለገላው ያሞቀው ውሀ ወደ ገንዳው እስኪወርድለት ድረስ ይጠባበቃል። የአበራ አእምሮ ካንድ ሀሳብ ወደሌላ ሀሳብ ስለሚጋልብ አንድ ነገር በተለይ ወስዶ አስከ መጨረሻው ድረስ ሊያስብበት አይችልም። ለዚህ ነበር ባለቅኔ ወይም ደራሲ የመሆን ተስፋውን ውስጡ ቀብሮ ያስቀረው። ነፍሱ ግን ራሷን ባንድ ነገር ለመግለጥ ዘለአለም እንደዋተተች ትኖራለች።"
        ),
        Book(
            id              = 6,
            title           = "ድርሻዬ",
            author          = "ይስማዕከ ወርቁ",
            category        = "ግጥም",
            coverColor      = 0xFF4B3832,
            pageCount       = 210,
            publicationYear = 1995,
            authorBio       = "ይስማዕከ ወርቁ ዘመናዊ ኢትዮጵያዊ ገጣሚ ሲሆን ብዙ ሽልማቶችን ያሸነፉ ናቸው።",
            summary         = "ድርሻዬ ስለ ሕይወት ትርጉምና ስለ ሀገር ፍቅር የሚናገሩ ግጥሞች ስብስብ ነው።",
        ),
        Book(
            id              = 7,
            title           = "የብርሃን ፍቅር",
            author          = "አዳም ረታ",
            category        = "ግጥም",
            coverColor      = 0xFF5A3E31,
            pageCount       = 240,
            publicationYear = 2005,
            authorBio       = "አዳም ረታ ዘመናዊ ኢትዮጵያዊ ደራሲ ሲሆን ልቦለዶቻቸው ዓለም አቀፍ ዕውቅና አግኝቷል።",
            summary         = "የብርሃን ፍቅር ስለ ፍቅርና ስለ ሕሊና ዓለም በስነ-ጽሑፋዊ ቋንቋ የሚናገር ሥራ ነው።",
        ),
        Book(
            id              = 8,
            title           = "የኢትዮጵያ ታሪክ",
            author          = "ተክለ ጻድቅ መኩሪያ",
            category        = "ታሪክ",
            coverColor      = 0xFF3C3530,
            pageCount       = 620,
            publicationYear = 1960,
            authorBio       = "ተክለ ጻድቅ መኩሪያ ታዋቂ ኢትዮጵያዊ ታሪክ ጸሐፊ ናቸው።",
            summary         = "ይህ መጽሐፍ ጥልቅ ታሪካዊ ጥናትን አካትቶ ስለ ኢትዮጵያ ጥንታዊ ታሪክ ሰፊ ትዝብቶችን ያቀርባል።",
        ),
    )

    val categories = listOf("ሁሉም", "ልቦለድ", "ግጥም", "ታሪክ", "ፍልስፍና")

    val sampleText = """
        ... (omitted for brevity) ...
    """.trimIndent()

    val historyEntries = listOf(
        HistoryEntry(1, all[0], "ከ2 ሰዓት በፊት"),
        HistoryEntry(2, all[1], "ከ5 ሰዓት በፊት"),
        HistoryEntry(3, all[2], "ትላንት 4:30"),
        HistoryEntry(4, all[3], "ትላንት 11:15")
    )

    val bookmarks = listOf(
        BookmarkEntry(1, featured, "ምዕራፍ ፩: የወርቁ ዘመን"),
        BookmarkEntry(2, all[1], "ምዕራፍ ፭: የከዋክብት ጉዞ"),
        BookmarkEntry(3, all[2], "መቅድም: የጥበብ መጀመሪያ"),
        BookmarkEntry(4, all[3], "ምዕራፍ ፱: ብርሃንና ጨለማ")
    )
}
