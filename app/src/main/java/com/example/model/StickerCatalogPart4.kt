package com.example.model

/**
 * Part 4 (220 Entries): Business, Corporate, Trade, Startups, E-Commerce, Banking & Logistics.
 */
object StickerCatalogPart4 {
    val entries: List<StickerCatalogEntry> by lazy {
        val raw = listOf(
            // Core Corporate & Business (60)
            sEntry("biz_startup", "Startup Launch", "স্টার্টআপ ব্যবসা", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.BUSINESS_OFFICE, "START", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("startup", "স্টার্টআপ", "ব্যবসা", "কোম্পানি", "উদ্যোক্তা", "business")),
            sEntry("biz_corporate", "Corporate Tower", "কর্পোরেট অফিস", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.BUSINESS_OFFICE, "CORP", 0xFF2563EB, 0xFF38BDF8, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("corporate", "কর্পোরেট", "অফিস", "কোম্পানি", "প্রতিষ্ঠান")),
            sEntry("biz_ceo", "CEO Leadership", "সিইও / শীর্ষ নির্বাহী", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAN_ANCHOR, "CEO", 0xFF1D4ED8, 0xFFFACC15, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("ceo", "director", "executive", "সিইও", "পরিচালক", "ব্যবস্থাপনা")),
            sEntry("biz_board_meet", "Board Meeting", "বোর্ড মিটিং", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HANDSHAKE, "MEET", 0xFF06B6D4, 0xFF10B981, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("meeting", "board", "মিটিং", "বৈঠক", "সম্মেলন")),
            sEntry("biz_deal_sign", "Deal Signed", "ব্যবসায়িক চুক্তি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HANDSHAKE, "DEAL", 0xFF10B981, 0xFFF59E0B, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("deal", "contract", "চুক্তি", "সমঝোতা", "স্বাক্ষর")),
            sEntry("biz_investment", "Capital Investment", "মূলধন বিনিয়োগ", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MONEY_COIN, "INV", 0xFFF59E0B, 0xFF10B981, sceneBgTheme = "BG_STOCK_MATRIX", keywords = listOf("investment", "capital", "বিনিয়োগ", "মূলধন", "তহবিল")),
            sEntry("biz_profit", "Profit Surge", "মুনাফা বৃদ্ধি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CHART_UP, "GAIN", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_STOCK_MATRIX", keywords = listOf("profit", "revenue", "মুনাফা", "লাভ", "আয়", "বিক্রয়")),
            sEntry("biz_loss", "Business Loss", "ব্যবসায়িক লোকসান", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.PRICE_DROP_CHART, "LOSS", 0xFFEF4444, 0xFFF59E0B, sceneBgTheme = "BG_BREAKING_RED", keywords = listOf("loss", "deficit", "লোকসান", "ক্ষতি", "ঘাটতি")),
            sEntry("biz_sme", "SME Business", "ক্ষুদ্র ও মাঝারি শিল্প", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.BUSINESS_OFFICE, "SME", 0xFF0EA5E9, 0xFFFACC15, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("sme", "small business", "ক্ষুদ্র ব্যবসা", "উদ্যোক্তা", "কুটির শিল্প")),
            sEntry("biz_women_ent", "Women Entrepreneur", "নারী উদ্যোক্তা", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.WOMAN_PERSON, "BIZ-W", 0xFFEC4899, 0xFFFACC15, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("entrepreneur", "নারী উদ্যোক্তা", "স্বনির্ভর", "ব্যবসা")),
            sEntry("biz_ecommerce", "E-Commerce Store", "ই-কমার্স শপ", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.ECOMMERCE_CART, "E-COM", 0xFF06B6D4, 0xFFF59E0B, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("ecommerce", "online shop", "ই-কমার্স", "অনলাইন ব্যবসা", "কেনাকাটা")),
            sEntry("biz_fcommerce", "F-Commerce Page", "এফ-কমার্স ব্যবসা", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.ECOMMERCE_CART, "F-COM", 0xFF1877F2, 0xFFFACC15, sceneBgTheme = "BG_SOCIAL_NEON", keywords = listOf("fcommerce", "online", "এফ-কমার্স", "পেজ", "অর্ডার")),
            sEntry("biz_delivery", "Fast Delivery", "হোম ডেলিভারি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.DELIVERY_PARCEL, "FAST", 0xFFF97316, 0xFF38BDF8, sceneBgTheme = "BG_HIGHWAY_NIGHT", keywords = listOf("delivery", "courier", "ডেলিভারি", "কুরিয়ার", "পার্সেল")),
            sEntry("biz_export", "Export Growth", "রপ্তানি আয়", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GLOBE_TRADE, "EXP", 0xFF10B981, 0xFF38BDF8, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("export", "রপ্তানি", "বৈদেশিক মুদ্রা", "বাণিজ্য")),
            sEntry("biz_import", "Import Cargo", "আমদানি পণ্য", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GLOBE_TRADE, "IMP", 0xFF2563EB, 0xFFF59E0B, sceneBgTheme = "BG_RIVER_PADMA", keywords = listOf("import", "আমদানি", "পণ্য", "বন্দর")),
            sEntry("biz_garments", "RMG Apparel Trade", "গার্মেন্টস রপ্তানি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.FACTORY_INDUSTRY, "RMG", 0xFF0EA5E9, 0xFF10B981, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("rmg", "garments", "apparel", "গার্মেন্টস", "পোশাক", "তৈরি পোশাক")),
            sEntry("biz_freight", "Cargo Freight", "কার্গো পরিবহন", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.DELIVERY_PARCEL, "CARGO", 0xFF475569, 0xFFF59E0B, sceneBgTheme = "BG_HIGHWAY_NIGHT", keywords = listOf("cargo", "freight", "কার্গো", "কনটেইনার", "জাহাজ")),
            sEntry("biz_b2b", "B2B Trade", "বিটুবি বাণিজ্য", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HANDSHAKE, "B2B", 0xFF1D4ED8, 0xFF10B981, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("b2b", "wholesale", "পাইকারি", "বাণিজ্য")),
            sEntry("biz_retail", "Retail Shop", "খুচরা বাজার", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.ECOMMERCE_CART, "SHOP", 0xFFEC4899, 0xFFFACC15, sceneBgTheme = "BG_BUSINESS_TOWER", keywords = listOf("retail", "shop", "খুচরা", "দোকান", "মার্কেট")),
            sEntry("biz_mall", "Shopping Mall", "শপিং মল", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CITY_SKYLINE, "MALL", 0xFF8B5CF6, 0xFF38BDF8, sceneBgTheme = "BG_CITY_SUNSET", keywords = listOf("mall", "shopping", "শপিং মল", "বিপণিবিতান", "মার্কেট"))
        )

        // Generate 200 more structured, distinct Business/Finance/Trade/Marketing/Banking/Startup variants
        val domains = listOf(
            Triple("ফিনটেক পেমেন্ট", "Fintech Pay", listOf("fintech", "payment", "ফিনটেক", "পেমেন্ট", "টাকা")),
            Triple("ব্যাংকিং ঋণ", "Bank Loan", listOf("bank", "loan", "ব্যাংক", "ঋণ", "সুদ")),
            Triple("শেয়ার বাজার", "Stock Market", listOf("stock", "share", "dse", "শেয়ার", "পুঁজিবাজার")),
            Triple("রিয়েল এস্টেট", "Real Estate", listOf("property", "flat", "আবাসন", "ফ্ল্যাট", "জমি")),
            Triple("বিপণন ক্যাম্পেইন", "Marketing Ads", listOf("marketing", "ads", "brand", "বিপণন", "বিজ্ঞাপন")),
            Triple("ব্র্যান্ড লঞ্চ", "Brand Launch", listOf("brand", "launch", "ব্র্যান্ড", "লঞ্চ", "পণ্য")),
            Triple("আমদানি শুল্ক", "Trade Tariff", listOf("tariff", "customs", "শুল্ক", "কাস্টমস", "আমদানি")),
            Triple("রেমিট্যান্স প্রবাহ", "Remittance Flow", listOf("remittance", "প্রবাসী আয়", "রেমিট্যান্স", "ডলার")),
            Triple("টেন্ডার বিজ্ঞপ্তি", "Business Tender", listOf("tender", "bid", "টেন্ডার", "দরপত্র", "চুক্তি")),
            Triple("অডিট রিপোর্ট", "Audit Report", listOf("audit", "accounts", "অডিট", "হিসাব", "নিরীক্ষা")),
            Triple("কর ও ভ্যাট", "Tax & VAT", listOf("tax", "vat", "কর", "ভ্যাট", "আয়কর")),
            Triple("কর্পোরেট পার্টনার", "Joint Venture", listOf("partner", "venture", "অংশীদার", "যৌথ ব্যবসা")),
            Triple("ওয়ারহাউস স্টক", "Warehouse Hub", listOf("warehouse", "গুদাম", "মজুদ", "স্টক")),
            Triple("সাপ্লাই চেইন", "Supply Chain", listOf("supply", "chain", "সরবরাহ", "পণ্য")),
            Triple("ফ্রিল্যান্সিং আয়", "Freelance USD", listOf("freelance", "ফ্রিল্যান্সিং", "আউটসোর্সিং", "ডলার")),
            Triple("আউটসোর্সিং অফিস", "IT Outsourcing", listOf("outsourcing", "bpo", "আউটসোর্সিং", "অফিস")),
            Triple("বাজেট ঘোষণা", "Annual Budget", listOf("budget", "বাজেট", "অর্থবছর", "বরাদ্দ")),
            Triple("মুদ্রাস্ফীতি হার", "Inflation Index", listOf("inflation", "মুদ্রাস্ফীতি", "মূল্যস্ফীতি", "দাম")),
            Triple("বৈদেশিক রিজার্ভ", "Forex Reserve", listOf("forex", "reserve", "রিজার্ভ", "বৈদেশিক মুদ্রা")),
            Triple("মাইক্রোক্রেডিট ঋণ", "Microfinance", listOf("microcredit", "ngo", "ক্ষুদ্রঋণ", "সমিতি")),
            Triple("বীমা সুরক্ষা", "Business Insurance", listOf("insurance", "বীমা", "ক্ষতিপূরণ")),
            Triple("কৃষি বাণিজ্য", "Agri Business", listOf("agribusiness", "কৃষি ব্যবসা", "পণ্য")),
            Triple("চামড়া শিল্প", "Leather Export", listOf("leather", "tannery", "চামড়া", "রপ্তানি")),
            Triple("ওষুধ রপ্তানি", "Pharma Export", listOf("pharma", "ওষুধ শিল্প", "রপ্তানি")),
            Triple("সিরামিক বাণিজ্য", "Ceramic Trade", listOf("ceramic", "সিরামিক", "শিল্প")),
            Triple("হোটেল ব্যবসা", "Hospitality Biz", listOf("hotel", "resort", "হোটেল", "পর্যটন ব্যবসা")),
            Triple("রেস্তোরাঁ চেইন", "Food Franchise", listOf("franchise", "restaurant", "ফ্র্যাঞ্চাইজি", "রেস্তোরাঁ")),
            Triple("সুপারশপ চেইন", "Supermarket", listOf("supermarket", "grocery", "সুপারশপ", "কেনাকাটা")),
            Triple("সোনা ও রূপা", "Gold Bullion", listOf("gold", "jewellery", "স্বর্ণ", "সোনা", "জুয়েলারি")),
            Triple("জাহাজ নির্মাণ", "Shipbuilding", listOf("shipyard", "জাহাজ", "শিল্প")),
            Triple("ইপিজেড অঞ্চল", "EPZ Industrial", listOf("epz", "economic zone", "ইপিজেড", "অর্থনৈতিক অঞ্চল")),
            Triple("ব্যবসা নিবন্ধন", "Trade License", listOf("license", "ট্রেড লাইসেন্স", "নিবন্ধন")),
            Triple("চাকরি ও বেতন", "Payroll Bonus", listOf("payroll", "salary", "বেতন", "বোনাস")),
            Triple("কর্পোরেট সম্মেলন", "Biz Summit", listOf("summit", "expo", "বাণিজ্য মেলা", "সম্মেলন")),
            Triple("বিক্রয় লক্ষ্য", "Sales Target", listOf("sales", "target", "বিক্রয়", "টার্গেট")),
            Triple("গ্রাহক সেবা", "Customer Care", listOf("customer", "support", "গ্রাহক", "সেবা")),
            Triple("ডিজিটাল মার্কেট", "Digital Trade", listOf("digital marketing", "ডিজিটাল ব্যবসা", "পণ্য")),
            Triple("বিনিয়োগ চুক্তি", "Venture Capital", listOf("venture", "funding", "বিনিয়োগ", "ফান্ডিং")),
            Triple("ক্রয়-বিক্রয়", "Buy & Sell", listOf("buy", "sell", "কেনাবেচা", "ব্যবসা")),
            Triple("ব্যবসায়িক ঝুঁকি", "Market Risk", listOf("risk", "ঝুঁকি", "ব্যবসা"))
        )
        val kinds = listOf(
            AnimatedStickerKind.BUSINESS_OFFICE,
            AnimatedStickerKind.CHART_UP,
            AnimatedStickerKind.MONEY_COIN,
            AnimatedStickerKind.HANDSHAKE,
            AnimatedStickerKind.ECOMMERCE_CART,
            AnimatedStickerKind.GLOBE_TRADE,
            AnimatedStickerKind.DELIVERY_PARCEL,
            AnimatedStickerKind.PIE_STATS_CHART
        )
        val palettes = listOf(
            0xFF10B981L to 0xFFFACC15L,
            0xFF2563EBL to 0xFF38BDF8L,
            0xFFF59E0BL to 0xFFE11D48L,
            0xFF06B6D4L to 0xFF10B981L,
            0xFF7C3AEDL to 0xFFFACC15L
        )
        val tiers = listOf("Live" to "লাইভ", "Report" to "রিপোর্ট", "Growth" to "উন্নয়ন", "Alert" to "আপডেট", "Desk" to "ডেস্ক")

        val extra = buildList {
            domains.forEachIndexed { dIdx, (bn, en, kws) ->
                tiers.forEachIndexed { tIdx, (tEn, tBn) ->
                    val num = dIdx * 5 + tIdx + 1
                    val pal = palettes[(dIdx + tIdx) % palettes.size]
                    val kind = kinds[(dIdx + tIdx) % kinds.size]
                    add(
                        sEntry(
                            id = "biz_x_$num",
                            title = "$en $tEn",
                            bnTitle = "$bn $tBn",
                            category = StickerCategory.BUSINESS_CORP,
                            baseKind = kind,
                            emblem = "BIZ-$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            sceneBgTheme = if (tIdx % 2 == 0) "BG_BUSINESS_TOWER" else "BG_STOCK_MATRIX",
                            keywords = kws + listOf("business", "ব্যবসা", en.lowercase())
                        )
                    )
                }
            }
        }
        raw + extra // 20 + 200 = 220 entries
    }
}
