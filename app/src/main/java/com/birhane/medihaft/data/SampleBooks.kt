package com.birhane.medihaft.data

import com.birhane.medihaft.model.Book
import com.birhane.medihaft.model.HistoryEntry
import com.birhane.medihaft.model.BookmarkEntry

/**
 * Original fictional sample data bundled as baseline offline content
 * for first-launch and offline preview states.
 */
object SampleBooks {

    val featured = Book(
        id              = 0,
        title           = "የንጋት መንገደኞች",
        author          = "አቤል ተስፋዬ (ምሳሌ)",
        category        = "ልቦለድ",
        coverColor      = 0xFF2E4033,
        pageCount       = 240,
        publicationYear = 2024,
        authorBio       = "አቤል ተስፋዬ ለዚህ መተግበሪያ የናሙና ቤተ-መጻሕፍት የተፈጠረ ልብ-ወለድ ደራሲ ነው።",
        summary         = "በተራራማ መንደር ውስጥ የሚኖሩ ሁለት ወጣቶች ስለ ትምህርት፣ ትዕግሥትና የወደፊት ተስፋ የሚያደርጉትን ጉዞ የሚተርክ አጭር ልቦለድ ናሙና።",
        content         = "ጠዋት ፀሐይ ከተራራው ጫፍ ስትወጣ የመንደሩ መንገዶች በብርሃን ይሞላሉ። ብርሃኑና ሰላም በየቀኑ ማለዳ ወደ ትምህርት ቤታቸው ሲሄዱ ስለሚያነቡት መጻሕፍትና ስለሚጽፉት ታሪኮች ይወያያሉ። የመጀመሪያው ምዕራፍ የሚጀምረው በትንሿ የድንጋይ ቤተ-መጻሕፍት ውስጥ ሲሆን፣ እዚያም ብዙ ያልተነበቡ ደብተሮችና የጥበብ ማስታወሻዎች ተቀምጠዋል። አንባቢው በዚህ ናሙና ጽሑፍ የፊደል አቀማመጥን፣ የመስመር ርቀትንና የንባብ ምቾትን መፈተሽ ይችላል።"
    )

    val all = listOf(
        Book(
            id              = 1,
            title           = "የዝናብ ማስታወሻ",
            author          = "ማህሌት ገብሬ (ምሳሌ)",
            category        = "ልቦለድ",
            coverColor      = 0xFF3B3228,
            pageCount       = 196,
            publicationYear = 2023,
            authorBio       = "ማህሌት ገብሬ ለናሙና ንባብ የተዘጋጀ ልብ-ወለድ የታሪክ ጸሐፊ ናት።",
            summary         = "በክረምት ወራት በአንዲት ትንሽ ከተማ የተጻፉ ማስታወሻዎችን መሠረት ያደረገ የናሙና ልቦለድ።",
            content         = "ዝናቡ በመስኮቱ ላይ ሲንኳኳ፣ ዳዊት የድሮውን ማስታወሻ ደብተር ገለጠ። በእያንዳንዱ ገጽ ላይ ስለ ወዳጅነት፣ ስለ ተስፋና ስለ ጊዜ ማለፍ የተጻፉ አጫጭር ሐሳቦች ነበሩ። ይህ ጽሑፍ ለመተግበሪያው የሙከራ ንባብ የተዘጋጀ ኦሪጅናል ናሙና ነው።"
        ),
        Book(
            id              = 2,
            title           = "የሰማይ ድምፅ",
            author          = "ዮናታን ብርሃኑ (ምሳሌ)",
            category        = "ልቦለድ",
            coverColor      = 0xFF5C3D2E,
            pageCount       = 215,
            publicationYear = 2022,
            authorBio       = "ዮናታን ብርሃኑ ለመተግበሪያው ናሙና መረጃ የተፈጠረ ልብ-ወለድ ደራሲ ነው።",
            summary         = "ስለ ሙዚቃና ስለ ጉዞ የተጻፈ አጭር የልቦለድ ናሙና።",
        ),
        Book(
            id              = 3,
            title           = "የብርሃን ጠብታ",
            author          = "ሳራ አለሙ (ምሳሌ)",
            category        = "ልቦለድ",
            coverColor      = 0xFF2A2520,
            pageCount       = 180,
            publicationYear = 2024,
            authorBio       = "ሳራ አለሙ ለአማርኛ ንባብ ናሙና የተፈጠረች ልብ-ወለድ ጸሐፊ ናት።",
            summary         = "የአንድ ወጣት አንባቢ የዕለት ተዕለት ትዝታዎችን የሚያሳይ የናሙና ጽሑፍ።",
        ),
        Book(
            id              = 4,
            title           = "የወንዙ ዳርቻ",
            author          = "ናሆም ደሳለኝ (ምሳሌ)",
            category        = "ታሪክ",
            coverColor      = 0xFF4A4038,
            pageCount       = 164,
            publicationYear = 2021,
            authorBio       = "ናሆም ደሳለኝ ለታሪክ ምድብ ናሙና የተፈጠረ ልብ-ወለድ ጸሐፊ ነው።",
            summary         = "በአንድ ጥንታዊ የንግድ መንገድ ዙሪያ የተፈጠረ የናሙና ታሪካዊ ትረካ።",
        ),
        Book(
            id              = 5,
            title           = "የጥበብ መስኮት",
            author          = "ትዕግሥት ወርቁ (ምሳሌ)",
            category        = "ልቦለድ",
            coverColor      = 0xFF3A2F25,
            pageCount       = 228,
            publicationYear = 2023,
            authorBio       = "ትዕግሥት ወርቁ ለመተግበሪያው የንባብ ሙከራ የተፈጠረች ልብ-ወለድ ጸሐፊ ናት።",
            summary         = "ስለ ንባብ ፍቅርና ስለ የዕውቀት ፍለጋ የሚያወሳ ኦሪጅናል የናሙና ልቦለድ።",
            content         = "ቤተ-መጻሕፍቱ ጸጥ ብሏል። በጠረጴዛው ላይ የተከፈተው መጽሐፍ በግዕዝ ፊደላት በግልጽ ተጽፏል። ቃላቱ ቀስ ብለው ሲነበቡ ሐሳቡ ይጠራል፤ የመስመሩም ርቀት ለዓይን ምቾት ይሰጣል።"
        ),
        Book(
            id              = 6,
            title           = "የንፋስ ዜማ",
            author          = "ዳንኤል ከበደ (ምሳሌ)",
            category        = "ግጥም",
            coverColor      = 0xFF4B3832,
            pageCount       = 140,
            publicationYear = 2022,
            authorBio       = "ዳንኤል ከበደ ለግጥም ምድብ ናሙና የተፈጠረ ልብ-ወለድ ገጣሚ ነው።",
            summary         = "ስለ ተፈጥሮ፣ ስለ ሰላምና ስለ ተስፋ የተጻፉ አጫጭር ግጥሞች ናሙና።",
        ),
        Book(
            id              = 7,
            title           = "የኮከብ ጉዞ",
            author          = "ራሄል መንግሥቱ (ምሳሌ)",
            category        = "ግጥም",
            coverColor      = 0xFF5A3E31,
            pageCount       = 152,
            publicationYear = 2024,
            authorBio       = "ራሄል መንግሥቱ ለናሙና ቤተ-መጻሕፍት የተፈጠረች ልብ-ወለድ ገጣሚ ናት።",
            summary         = "የምሽት ሰማይንና የሕይወትን ጉዞ የሚያንጸባርቅ የናሙና ግጥም ስብስብ።",
        ),
        Book(
            id              = 8,
            title           = "የዘመን ድልድይ",
            author          = "ኤርሚያስ ታደሰ (ምሳሌ)",
            category        = "ታሪክ",
            coverColor      = 0xFF3C3530,
            pageCount       = 260,
            publicationYear = 2020,
            authorBio       = "ኤርሚያስ ታደሰ ለታሪክ ናሙና የተፈጠረ ልብ-ወለድ ጸሐፊ ነው።",
            summary         = "የባህልና የትውልድ ግንኙነትን የሚዳስስ ኦሪጅናል የናሙና ጽሑፍ።",
        ),
    )

    val categories = listOf("ሁሉም", "ልቦለድ", "ግጥም", "ታሪክ", "ፍልስፍና")

    val sampleText = """
        ይህ ለአማርኛ ንባብ መተግበሪያ የተዘጋጀ ኦሪጅናል የናሙና ጽሑፍ ነው።
    """.trimIndent()

    val historyEntries = listOf(
        HistoryEntry(1, all[0], "ከ2 ሰዓት በፊት"),
        HistoryEntry(2, all[1], "ከ5 ሰዓት በፊት"),
        HistoryEntry(3, all[2], "ትላንት 4:30"),
        HistoryEntry(4, all[3], "ትላንት 11:15")
    )

    val bookmarks = listOf(
        BookmarkEntry(1, featured, "ምዕራፍ ፩: የመንደሩ መንገድ"),
        BookmarkEntry(2, all[1], "ምዕራፍ ፪: የዝናብ ቀን"),
        BookmarkEntry(3, all[2], "መቅድም: የንባብ መጀመሪያ"),
        BookmarkEntry(4, all[3], "ምዕራፍ ፫: የወንዙ ዳርቻ")
    )
}
