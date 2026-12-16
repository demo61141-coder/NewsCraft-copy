package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Mega Vehicles, Transport & Exact Crash/Collision Scenarios Pack (Part 68):
 * Every vehicle type + exact compound crash/accident news scenarios requested by users:
 * Motorcycle-Bus collision ("মোটর সাইকেল বাস সংঘর্ষ নিহত ২"), Bus-Truck, CNG, Auto-Rickshaw,
 * Launch/Ferry engine failure & sinking missing hundreds ("ইঞ্জিন সমস্যা লঞ্চ ডুবি নিখোঁজ শতাধিক"),
 * Plane/Helicopter crash ("বিমান বিধ্বস্ত"), Ambulance, Fire Engine, Train, Metro, Ship, etc.
 */
internal object StickerCatalogPart68 {
    private val vehicleCrashSeeds: List<SeedSpec> = listOf(
        // Exact Multi-Vehicle Collision Breaking News Scenarios
        SeedSpec("crash_bike_bus", "Motorcycle Bus Collision", "মোটরসাইকেল ও বাস সংঘর্ষ", AnimatedStickerKind.STORY_VEHICLE_COLLISION_NEWS, "BIKE", "BG_BREAKING_RED_DARK", listOf("মোটরসাইকেল বাস সংঘর্ষ", "মোটর সাইকেল বাস সংঘর্ষ", "বাইক বাস সংঘর্ষ", "মোটরসাইকেল ও বাস", "মোটর সাইকেল", "মোটরসাইকেল দুর্ঘটনা", "বাইক দুর্ঘটনা", "বাসের ধাক্কায় বাইক", "motorcycle bus crash"), StickerCategory.WAR_FIGHT),
        SeedSpec("crash_bus_truck", "Bus Truck Head-On Crash", "বাস ও ট্রাক মুখোমুখি সংঘর্ষ", AnimatedStickerKind.STORY_VEHICLE_COLLISION_NEWS, "BUS", "BG_HIGHWAY_CONVOY", listOf("বাস ট্রাক সংঘর্ষ", "মুখোমুখি সংঘর্ষ", "যাত্রীবাহী বাস", "বাস দুর্ঘটনা", "বাস উল্টে", "বাস খাদে", "bus truck collision"), StickerCategory.WAR_FIGHT),
        SeedSpec("crash_cng_auto", "CNG & Easy-Bike Collision", "সিএনজি ও অটোরিকশা সংঘর্ষ", AnimatedStickerKind.STORY_VEHICLE_COLLISION_NEWS, "CNG", "BG_HIGHWAY_CONVOY", listOf("সিএনজি সংঘর্ষ", "সিএনজি দুর্ঘটনা", "অটোরিকশা সংঘর্ষ", "ব্যাটারিচালিত অটো", "ইজিবাইক দুর্ঘটনা", "নসিমন করিমন", "লেগুনা দুর্ঘটনা", "cng auto crash"), StickerCategory.WAR_FIGHT),
        SeedSpec("crash_car_micro", "Private Car Microbus Crash", "প্রাইভেটকার ও মাইক্রোবাস দুর্ঘটনা", AnimatedStickerKind.STORY_VEHICLE_COLLISION_NEWS, "CAR", "BG_HIGHWAY_NIGHT", listOf("প্রাইভেটকার দুর্ঘটনা", "মাইক্রোবাস দুর্ঘটনা", "পিকআপ ভ্যান সংঘর্ষ", "কাভার্ডভ্যান সংঘর্ষ", "গাড়ি নিয়ন্ত্রণ হারিয়ে", "car crash"), StickerCategory.WAR_FIGHT),
        SeedSpec("crash_truck_pedestrian", "Truck Run-Over Alert", "ট্রাক ও লরি চাপায় দুর্ঘটনা", AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE, "TRK", "BG_HIGHWAY_CONVOY", listOf("ট্রাকের চাকায়", "ট্রাক চাপা", "লরি দুর্ঘটনা", "বালুবাহী ট্রাক", "ডাম্প ট্রাক", "পণ্যবাহী ট্রাক দুর্ঘটনা", "truck accident"), StickerCategory.WAR_FIGHT),
        SeedSpec("crash_launch_engine_sink", "Launch Engine Fail & Sink", "ইঞ্জিন সমস্যায় লঞ্চ ডুবি ও নিখোঁজ", AnimatedStickerKind.STORY_LAUNCH_WATER_RESCUE, "LNCH", "BG_FLOOD_STORM", listOf("লঞ্চ ডুবি", "লঞ্চডুবি", "লচ ডুবি", "লচজে ডুবি", "ইঞ্জিন সমস্যা লঞ্চ", "হঠাৎ ইঞ্জিন সমস্যা", "নিখোঁজ শতাধিক", "ফেরি ডুবি", "নৌকা ডুবি", "ট্রলার ডুবি", "নদীতে লঞ্চ ডুবে", "launch sinking missing"), StickerCategory.WATER_SKY),
        SeedSpec("crash_plane_aviation", "Plane & Helicopter Crash", "বিমান ও হেলিকপ্টার বিধ্বস্ত", AnimatedStickerKind.STORY_AVIATION_CRASH_ALERT, "AIR", "BG_BREAKING_RED_DARK", listOf("বিমান বিধ্বস্ত", "প্লেন ক্র্যাশ", "উড়োজাহাজ বিধ্বস্ত", "হেলিকপ্টার বিধ্বস্ত", "বিমান দুর্ঘটনা", "যুদ্ধবিমান বিধ্বস্ত", "রানওয়েতে বিমান", "plane crash", "helicopter crash"), StickerCategory.AIR_SKY),
        SeedSpec("crash_train_derail", "Train Collision & Derail", "ট্রেন দুর্ঘটনা ও বগি লাইনচ্যুত", AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE, "RAIL", "BG_HIGHWAY_CONVOY", listOf("ট্রেন দুর্ঘটনা", "রেল দুর্ঘটনা", "বগি লাইনচ্যুত", "ট্রেনের ধাক্কায়", "রেলক্রসিং সংঘর্ষ", "train derailment"), StickerCategory.WAR_FIGHT),
        // Complete Fleet of Everyday & Specialized Vehicles ("সমস্ত গাড়ি")
        SeedSpec("veh_motorcycle_bike", "Motorcycle / Motorbike", "মোটরসাইকেল ও বাইক", AnimatedStickerKind.SPEED_CAR, "MOTO", "BG_HIGHWAY_CONVOY", listOf("মোটরসাইকেল", "মোটর সাইকেল", "বাইক", "স্কুটি", "স্কুটার", "হোন্ডা", "motorcycle", "motorbike", "bike"), StickerCategory.CITY_ROAD),
        SeedSpec("veh_passenger_bus", "City & Highway Bus", "যাত্রীবাহী বাস ও কোচ", AnimatedStickerKind.CITY_BUS, "BUS", "BG_HIGHWAY_CONVOY", listOf("বাস", "যাত্রীবাহী বাস", "দূরপাল্লার বাস", "নাইট কোচ", "এসি বাস", "মিনিবাস", "বিআরটিসি বাস", "passenger bus"), StickerCategory.CITY_ROAD),
        SeedSpec("veh_cargo_truck", "Heavy Truck & Lorry", "ট্রাক, লরি ও কাভার্ডভ্যান", AnimatedStickerKind.SPEED_CAR, "TRCK", "BG_HIGHWAY_CONVOY", listOf("ট্রাক", "লরি", "কাভার্ডভ্যান", "পিকআপ", "ডাম্পার", "কনটেইনার ট্রাক", "ট্যাংকলরি", "truck", "lorry"), StickerCategory.CITY_ROAD),
        SeedSpec("veh_private_car", "Private Car & SUV Sedan", "প্রাইভেটকার, জিপ ও সেডান", AnimatedStickerKind.SPEED_CAR, "SUV", "BG_CITY_NIGHT", listOf("প্রাইভেটকার", "প্রাইভেট কার", "কার", "গাড়ি", "জিপ গাড়ি", "মাইক্রোবাস", "ট্যাক্সি", "উবার", "সেডান", "private car", "suv"), StickerCategory.CITY_ROAD),
        SeedSpec("veh_cng_rickshaw", "CNG Auto & Rickshaw", "সিএনজি, অটো ও রিকশা", AnimatedStickerKind.SPEED_CAR, "AUTO", "BG_CITY_NIGHT", listOf("সিএনজি", "অটোরিকশা", "ইজিবাইক", "রিকশা", "ভ্যানগাড়ি", "লেগুনা", "টমটম", "বাইসাইকেল", "সাইকেল", "rickshaw", "bicycle"), StickerCategory.CITY_ROAD),
        SeedSpec("veh_ambulance_ems", "Emergency Ambulance", "অ্যাম্বুলেন্স ও জরুরি পরিবহন", AnimatedStickerKind.SVG_MEDICAL_AID, "AMB", "BG_MEDICAL_CLEAN", listOf("অ্যাম্বুলেন্স", "জরুরি অ্যাম্বুলেন্স", "আইসিইউ অ্যাম্বুলেন্স", "রোগীবাহী গাড়ি", "ambulance"), StickerCategory.HEALTH_RESCUE),
        SeedSpec("veh_fire_truck", "Fire Service Engine", "ফায়ার সার্ভিস ও দমকল গাড়ি", AnimatedStickerKind.FIRE_FLAME, "FIRE", "BG_BREAKING_RED_DARK", listOf("ফায়ার সার্ভিস", "দমকল বাহিনী", "দমকল গাড়ি", "অগ্নিনির্বাপক গাড়ি", "fire truck", "fire brigade"), StickerCategory.HEALTH_RESCUE),
        SeedSpec("veh_police_van", "Police Patrol & Prison Van", "পুলিশ ভ্যান ও টহল গাড়ি", AnimatedStickerKind.SHIELD_DEFENSE, "POL", "BG_POLICE_SIREN", listOf("পুলিশ ভ্যান", "পুলিশের গাড়ি", "প্রিজন ভ্যান", "র‍্যাবের গাড়ি", "টহল গাড়ি", "police van"), StickerCategory.CRIME_CONFLICT),
        SeedSpec("veh_train_metro", "Express Train & Metro Rail", "এক্সপ্রেস ট্রেন ও মেট্রোরেল", AnimatedStickerKind.FLAT_BRIDGE_TRAIN, "TRN", "BG_CITY_NIGHT", listOf("রেলগাড়ি", "ট্রেন", "আন্তঃনগর ট্রেন", "মেট্রোরেল", "বুলেট ট্রেন", "কমিউটার ট্রেন", "মালবাহী ট্রেন", "express train", "metro rail"), StickerCategory.CITY_ROAD),
        SeedSpec("veh_launch_ferry", "River Launch & Ferry Ship", "লঞ্চ, ফেরি ও জাহাজ", AnimatedStickerKind.RIVER_LAUNCH, "SHIP", "BG_DEF_MARITIME_FLEET", listOf("লঞ্চ", "ফেরি", "স্টিমার", "স্পিডবোট", "ট্রলার", "নৌকা", "মালবাহী জাহাজ", "কনটেইনার জাহাজ", "প্রমোদতরী", "river launch", "ferry", "boat"), StickerCategory.WATER_SKY),
        SeedSpec("veh_airplane_jet", "Commercial Airplane & Heli", "উড়োজাহাজ ও হেলিকপ্টার", AnimatedStickerKind.AIRPLANE, "JET", "BG_AIR_SKY", listOf("বিমান", "উড়োজাহাজ", "যাত্রীবাহী বিমান", "কার্গো বিমান", "হেলিকপ্টার", "এয়ার অ্যাম্বুলেন্স", "চার্টার্ড বিমান", "airplane", "helicopter"), StickerCategory.AIR_SKY),
        SeedSpec("veh_tractor_crane", "Tractor Bulldozer & Crane", "ট্রাক্টর, বুলডোজার ও ক্রেন", AnimatedStickerKind.ROAD_EXCAVATOR, "CRNE", "BG_CONSTRUCTION", listOf("ট্রাক্টর", "বুলডোজার", "এক্সকাভেটর", "ভেকু", "ক্রেন", "রোড রোলার", "ফর্কলিফট", "tractor", "bulldozer", "crane"), StickerCategory.CITY_ROAD),
        SeedSpec("veh_ev_electric_car", "Electric Vehicle & Tesla", "ইলেকট্রিক গাড়ি ও হাইব্রিড", AnimatedStickerKind.SPEED_CAR, "EV", "BG_CYBER_BLUE", listOf("ইলেকট্রিক গাড়ি", "ইভি কার", "টেসলা", "স্বয়ংক্রিয় গাড়ি", "ড্রাইভারলেস কার", "electric car", "tesla"), StickerCategory.TECH_MONEY),
        SeedSpec("veh_traffic_jam_road", "Traffic Jam & Toll Plaza", "যানজট, টোল প্লাজা ও সড়ক", AnimatedStickerKind.STORY_ROAD_BARRICADE_BUS, "JAM", "BG_HIGHWAY_CONVOY", listOf("যানজট", "তীব্র যানজট", "টোল প্লাজা", "মহাসড়ক", "ফ্লাইওভার", "এক্সপ্রেসওয়ে", "আন্ডারপাস", "traffic jam"), StickerCategory.CITY_ROAD)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("veh68", vehicleCrashSeeds, StickerCategory.CITY_ROAD)
    }
}
