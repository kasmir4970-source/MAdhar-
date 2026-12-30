package com.example.data

val documentGuidesPart3: List<DocumentGuide> = listOf(
    DocumentGuide(
        id = "banglarbhumi",
        category = DocCategory.STATE,
        iconKey = "banglarbhumi",
        title = BilingualText("বাংলারভূমি (জমি ও খতিয়ান)", "Banglarbhumi (Land Records WB)"),
        shortTitle = BilingualText("বাংলারভূমি", "Banglarbhumi"),
        authority = BilingualText("পশ্চিমবঙ্গ ভূমি ও ভূমি সংস্কার দপ্তর", "Dept. of Land & Land Reforms, WB"),
        summary = BilingualText(
            "জমির খতিয়ান ও দাগ নম্বর যাচাই, মিউটেশন আবেদন, ওয়ারিশ, কনভার্সন ও পর্চার কপি।",
            "Check West Bengal land khatian & plot details, apply for mutation, conversion, and ROR copy."
        ),
        whatYouCanDo = listOf(
            BilingualText("খতিয়ান ও দাগ নম্বর দিয়ে জমির তথ্য খোঁজা", "Search land details by Khatian / Plot"),
            BilingualText("অনলাইন মিউটেশন ও কনভার্সন আবেদন", "Online mutation & conversion application"),
            BilingualText("সার্টিফায়েড পর্চা ও মৌজা ম্যাপের আবেদন", "Request certified ROR & mouza map"),
            BilingualText("আবেদনের স্ট্যাটাস ও ফি যাচাই", "Track case status & fee details")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("Banglarbhumi অফিসিয়াল পোর্টাল", "Banglarbhumi Official Portal"),
                url = "https://banglarbhumi.gov.in",
                domain = "banglarbhumi.gov.in",
                note = BilingualText("পশ্চিমবঙ্গের জমি সংক্রান্ত সব অনলাইন সেবা", "All WB land record & mutation services")
            )
        ),
        steps = listOf(
            BilingualText(
                "banglarbhumi.gov.in খুলে 'Citizen Services' ব্যবহারের জন্য Sign Up করে মোবাইল OTP দিয়ে লগইন করুন।",
                "Open banglarbhumi.gov.in and sign up/login using mobile OTP for Citizen Services."
            ),
            BilingualText(
                "শুধু জমির তথ্য দেখতে 'Know Your Property' তে জেলা, ব্লক, মৌজা ও খতিয়ান/দাগ নম্বর দিন।",
                "To view records, open 'Know Your Property' and enter District, Block, Mouza & Khatian/Plot."
            ),
            BilingualText(
                "মিউটেশন বা পর্চার জন্য 'Online Application' থেকে প্রয়োজনীয় ফর্ম পূরণ করে দলিল আপলোড করুন।",
                "For mutation or ROR, fill the Online Application form and upload supporting deeds."
            ),
            BilingualText(
                "GRN নম্বর ও কেস নম্বর সংরক্ষণ করুন—এটি দিয়ে শুনানির তারিখ ও অনুমোদন দেখা যাবে।",
                "Keep your GRN and case number safe to track hearing dates and approval."
            )
        ),
        requiredDocs = listOf(
            BilingualText("জমির দলিল (Registered Deed) ও পূর্বের পর্চা", "Registered sale deed & previous ROR"),
            BilingualText("খতিয়ান ও দাগ নম্বরের সঠিক তথ্য", "Exact Khatian, Plot & Mouza details"),
            BilingualText("আবেদনকারীর আধার / পরিচয়পত্র ও মোবাইল নম্বর", "Applicant ID proof & active mobile")
        ),
        feeInfo = BilingualText(
            "তথ্য দেখা: বিনামূল্যে · মিউটেশন/পর্চা: সরকারি নির্ধারিত ফি",
            "Viewing records: Free · Mutation/ROR: Prescribed govt fee"
        ),
        processingTime = BilingualText("তথ্য দেখা তাৎক্ষণিক · মিউটেশন যাচাই সাপেক্ষে", "Instant lookup · Mutation varies by office"),
        tips = listOf(
            BilingualText(
                "সর্বদা banglarbhumi.gov.in ডোমেইন দেখে লগইন করুন এবং রসিদ ডাউনলোড করে রাখুন।",
                "Always verify banglarbhumi.gov.in before logging in and keep payment receipts."
            )
        )
    ),
    DocumentGuide(
        id = "wbfood",
        category = DocCategory.STATE,
        iconKey = "wbfood",
        title = BilingualText("পশ্চিমবঙ্গ রেশন কার্ড (WB Food)", "WB Digital Ration Card"),
        shortTitle = BilingualText("WB রেশন কার্ড", "WB Ration Card"),
        authority = BilingualText("খাদ্য ও সরবরাহ দপ্তর, পশ্চিমবঙ্গ", "Food & Supplies Dept., WB"),
        summary = BilingualText(
            "নতুন ডিজিটাল রেশন কার্ড আবেদন, e-Ration ডাউনলোড, নাম/ঠিকানা সংশোধন ও আধার লিংক।",
            "Apply for WB digital ration card, download e-Ration, update family members & Aadhaar link."
        ),
        whatYouCanDo = listOf(
            BilingualText("ই-রেশন কার্ড (PDF) ডাউনলোড", "Download digital e-Ration card"),
            BilingualText("নতুন সদস্য যোগ ও সংশোধন (Form 4 / 5)", "Add member or correct details"),
            BilingualText("রেশন কার্ডের সাথে আধার ও মোবাইল লিংক", "Link Aadhaar & mobile number"),
            BilingualText("আবেদনের স্ট্যাটাস ও ডিলার খোঁজা", "Track status & find ration shop")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("WB Food পোর্টাল", "WB Food Portal"),
                url = "https://food.wb.gov.in",
                domain = "food.wb.gov.in",
                note = BilingualText("পশ্চিমবঙ্গ খাদ্য ও সরবরাহ দপ্তরের প্রধান পোর্টাল", "Main WB Food & Supplies portal")
            ),
            PortalLink(
                label = BilingualText("WB Smart PDS", "WB Smart PDS"),
                url = "https://wb.smartpds.nic.in",
                domain = "wb.smartpds.nic.in",
                note = BilingualText("স্মার্ট পিডিএস ও রেশন তথ্য পোর্টাল", "Smart PDS & ration info")
            )
        ),
        steps = listOf(
            BilingualText(
                "food.wb.gov.in এ গিয়ে 'Citizen' → 'Ration Card Services' অংশে যান।",
                "Visit food.wb.gov.in and navigate to Citizen → Ration Card Services."
            ),
            BilingualText(
                "আধার লিংকড মোবাইল নম্বর ও OTP দিয়ে লগইন করে সঠিক ফর্ম (নতুন/সংশোধন/সদস্য যোগ) বেছে নিন।",
                "Sign in using mobile OTP and pick the right form for your request."
            ),
            BilingualText(
                "পরিবারের সদস্যদের আধার ও প্রয়োজনীয় নথি আপলোড করে সাবমিট করুন।",
                "Upload family Aadhaar copies and required documents, then submit."
            ),
            BilingualText(
                "অনুমোদনের পর 'Download e-Ration Card' অপশন থেকে সাথে সাথে কার্ড সংগ্রহ করুন।",
                "Once approved, download your e-Ration card from the portal immediately."
            )
        ),
        requiredDocs = listOf(
            BilingualText("পরিবারের সবার আধার কার্ড", "Aadhaar cards of all family members"),
            BilingualText("জন্ম সনদ (নবজাতক সদস্য যোগের ক্ষেত্রে)", "Birth certificate (for newborn addition)"),
            BilingualText("চালু মোবাইল নম্বর", "Active mobile number")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("সাধারণত ১৫–৩০ দিন", "Typically 15–30 days"),
        tips = listOf(
            BilingualText(
                "একই পরিবারের সবার মোবাইল ও আধার e-KYC সম্পন্ন থাকলে ই-রেশন ডাউনলোড সহজ হয়।",
                "Keep Aadhaar & mobile e-KYC updated to download e-Ration smoothly."
            )
        )
    ),
    DocumentGuide(
        id = "wbedistrict",
        category = DocCategory.STATE,
        iconKey = "wbedistrict",
        title = BilingualText("পশ্চিমবঙ্গ ই-ডিস্ট্রিক্ট (WB e-District)", "West Bengal e-District"),
        shortTitle = BilingualText("WB e-District", "WB e-District"),
        authority = BilingualText("পশ্চিমবঙ্গ সরকার", "Govt of West Bengal"),
        summary = BilingualText(
            "ইনকাম সার্টিফিকেট, ডোমিসাইল/রেসিডেনশিয়াল সনদ, দূরত্ব শংসাপত্র ও অন্যান্য রাজ্য সনদ।",
            "Online Income, Domicile/Residential, Caste & citizen certificates for West Bengal."
        ),
        whatYouCanDo = listOf(
            BilingualText("বার্ষিক আয়ের শংসাপত্র (Income Cert)", "Annual Income Certificate"),
            BilingualText("স্থায়ী বসবাসের সনদ (Domicile / Residential)", "Domicile / Residential Certificate"),
            BilingualText("সার্টিফিকেট যাচাই ও ডাউনলোড", "Verify & download issued certificate")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("WB e-District পোর্টাল", "WB e-District Portal"),
                url = "https://edistrict.wb.gov.in",
                domain = "edistrict.wb.gov.in",
                note = BilingualText("পশ্চিমবঙ্গের অনলাইন সার্টিফিকেট পোর্টাল", "Official WB citizen certificate portal")
            )
        ),
        steps = listOf(
            BilingualText(
                "edistrict.wb.gov.in খুলে নতুন হলে 'Citizen Registration' সম্পন্ন করুন।",
                "Open edistrict.wb.gov.in and complete Citizen Registration if new."
            ),
            BilingualText(
                "লগইন করে প্রয়োজনীয় সনদ (যেমন Income বা Domicile Certificate) নির্বাচন করুন।",
                "Log in and choose the certificate you need (Income, Domicile, etc.)."
            ),
            BilingualText(
                "ব্যক্তিগত তথ্য ও স্থানীয় সুপারিশ/প্রমাণপত্র স্ক্যান করে আপলোড ও সাবমিট করুন।",
                "Fill in personal details, upload required scanned proofs, and submit."
            ),
            BilingualText(
                "AIN নম্বর দিয়ে স্ট্যাটাস দেখে অনুমোদিত ডিজিটাল সনদ ডাউনলোড করুন।",
                "Track using your AIN number and download the digitally signed certificate."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার / ভোটার / রেশন কার্ড", "Aadhaar / Voter ID / Ration Card"),
            BilingualText("বাসিন্দা/আয়ের সমর্থনে প্রমাণপত্র ও ছবি", "Supporting proof & passport photo"),
            BilingualText("মোবাইল নম্বর (OTP ও SMS আপডেটের জন্য)", "Active mobile number")
        ),
        feeInfo = BilingualText("সরকারি পোর্টালে সাধারণত বিনামূল্যে", "Generally Free on official portal"),
        processingTime = BilingualText("সাধারণত ১৫–৩০ দিন", "Typically 15–30 days"),
        tips = listOf(
            BilingualText(
                "স্ক্যান করা ছবি পরিষ্কার ও সঠিক সাইজে আপলোড করলে আবেদন দ্রুত অনুমোদিত হয়।",
                "Clear scanned documents within file-size limits speed up approval."
            )
        )
    ),
    DocumentGuide(
        id = "swasthyasathi",
        category = DocCategory.STATE,
        iconKey = "swasthyasathi",
        title = BilingualText("স্বাস্থ্যসাথী কার্ড (Swasthya Sathi)", "Swasthya Sathi Card (WB)"),
        shortTitle = BilingualText("স্বাস্থ্যসাথী", "Swasthya Sathi"),
        authority = BilingualText("স্বাস্থ্য ও পরিবার কল্যাণ দপ্তর, পশ্চিমবঙ্গ", "Health & Family Welfare Dept., WB"),
        summary = BilingualText(
            "স্বাস্থ্যসাথী কার্ডে নাম খোঁজা, হাসপাতালের তালিকা দেখা, ফর্ম ও কার্ড স্ট্যাটাস যাচাই।",
            "Find your name in Swasthya Sathi, view empanelled hospitals, download forms & check status."
        ),
        whatYouCanDo = listOf(
            BilingualText("তালিকায় পরিবারের নাম ও URN যাচাই", "Search family name & URN status"),
            BilingualText("অনুমোদিত হাসপাতালের তালিকা খোঁজা", "Find empanelled hospitals"),
            BilingualText("ফর্ম (Form A / B / C / D) ডাউনলোড", "Download official application forms")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("স্বাস্থ্যসাথী অফিসিয়াল পোর্টাল", "Swasthya Sathi Official Portal"),
                url = "https://swasthyasathi.gov.in",
                domain = "swasthyasathi.gov.in",
                note = BilingualText("নাম যাচাই, হাসপাতাল তালিকা ও ফর্ম", "Name lookup, hospitals & forms")
            )
        ),
        steps = listOf(
            BilingualText(
                "swasthyasathi.gov.in ওয়েবসাইটে গিয়ে 'Find Your Name' অপশনে ক্লিক করুন।",
                "Visit swasthyasathi.gov.in and select 'Find Your Name'."
            ),
            BilingualText(
                "মোবাইল নম্বর OTP দিয়ে যাচাই করে জেলা ও আধার/খাদ্যসাথী নম্বর দিয়ে পরিবারের তথ্য খুঁজুন।",
                "Verify mobile OTP, then search using district and Aadhaar/Khadya Sathi number."
            ),
            BilingualText(
                "নতুন আবেদন বা সদস্য পরিবর্তনের জন্য পোর্টাল থেকে ফর্ম ডাউনলোড করে দুয়ারে সরকার বা BDO/পৌরসভা ক্যাম্পে জমা দিন।",
                "For new cards or member updates, submit the official form at Duare Sarkar / BDO office."
            )
        ),
        requiredDocs = listOf(
            BilingualText("পরিবারের সবার আধার ও খাদ্যসাথী (রেশন) কার্ড", "Aadhaar & Ration cards of family members"),
            BilingualText("মোবাইল নম্বর (OTP ও তথ্য পাওয়ার জন্য)", "Active mobile number"),
            BilingualText("সঠিক ফর্ম (A/B/C/D)", "Applicable official form")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("ক্যাম্প/দপ্তরের যাচাই সাপেক্ষে", "Depends on local verification cycle"),
        tips = listOf(
            BilingualText(
                "জরুরি প্রয়োজনে হাসপাতালে যাওয়ার আগে 'Hospital Details' থেকে কার্ডটি চলে কিনা দেখে নিন।",
                "Check 'Hospital Details' on the site to confirm empanelment before visiting."
            )
        ),
        helpline = "1800-345-5384"
    ),
    DocumentGuide(
        id = "vishwakarma",
        category = DocCategory.WORK,
        iconKey = "vishwakarma",
        title = BilingualText("পিএম বিশ্বকর্মা কার্ড ও নিবন্ধন", "PM Vishwakarma Artisan Card"),
        shortTitle = BilingualText("PM বিশ্বকর্মা", "PM Vishwakarma"),
        authority = BilingualText("MSME মন্ত্রক, ভারত সরকার", "Ministry of MSME"),
        summary = BilingualText(
            "কারিগর ও হস্তশিল্পীদের জন্য পিএম বিশ্বকর্মা নিবন্ধন, ডিজিটাল আইডি, প্রশিক্ষণ ও সনদ।",
            "Registration, digital ID, skill training, and certificate for traditional artisans & craftspeople."
        ),
        whatYouCanDo = listOf(
            BilingualText("কারিগর হিসেবে নিবন্ধন ও ডিজিটাল ID", "Artisan registration & digital ID"),
            BilingualText("ট্রেড যাচাই ও স্ট্যাটাস দেখা", "Track trade verification status"),
            BilingualText("সনদ ও টুলকিট সুবিধা সংক্রান্ত তথ্য", "Certificate & training details")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("PM Vishwakarma পোর্টাল", "PM Vishwakarma Portal"),
                url = "https://www.pmvishwakarma.gov.in",
                domain = "pmvishwakarma.gov.in",
                note = BilingualText("অফিসিয়াল স্কিম তথ্য ও লগইন", "Official registration & scheme info")
            )
        ),
        steps = listOf(
            BilingualText(
                "pmvishwakarma.gov.in ওয়েবসাইটে ১৮টি যোগ্য পেশার তালিকা ও আপনার যোগ্যতা যাচাই করুন।",
                "Check eligibility across the 18 covered trades on pmvishwakarma.gov.in."
            ),
            BilingualText(
                "নিকটবর্তী CSC কেন্দ্রে গিয়ে আধার e-KYC ও মোবাইল OTP যাচাইয়ের মাধ্যমে আবেদন করুন।",
                "Complete Aadhaar e-KYC and registration at your nearest CSC center."
            ),
            BilingualText(
                "গ্রাম পঞ্চায়েত/পৌরসভা, জেলা ও রাজ্য স্তরের যাচাই শেষে ডিজিটাল সনদ ও আইডি কার্ড পাবেন।",
                "After multi-level verification, download your certificate & ID from the portal."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার কার্ড ও মোবাইল নম্বর", "Aadhaar Card & linked mobile"),
            BilingualText("রেশন কার্ড / পরিবারের বিবরণ", "Ration card / family details"),
            BilingualText("ব্যাংক পাসবুক ও IFSC কোড", "Bank passbook & IFSC")
        ),
        feeInfo = BilingualText("বিনামূল্যে", "Free"),
        processingTime = BilingualText("যাচাইয়ের পর সাধারণত কয়েক সপ্তাহ", "Few weeks post verification"),
        tips = listOf(
            BilingualText(
                "প্রতিটি পরিবার থেকে কেবল একজন সদস্য এই প্রকল্পে আবেদন করতে পারবেন।",
                "Only one member per family is eligible to apply under this scheme."
            )
        )
    ),
    DocumentGuide(
        id = "pmay",
        category = DocCategory.DIGITAL,
        iconKey = "pmay",
        title = BilingualText("প্রধানমন্ত্রী আবাস যোজনা (PMAY)", "PM Awas Yojana (PMAY)"),
        shortTitle = BilingualText("আবাস যোজনা", "PM Awas Yojana"),
        authority = BilingualText("আবাসন ও নগর বিষয়ক / গ্রামীণ উন্নয়ন মন্ত্রক", "MoHUA / MoRD, Govt of India"),
        summary = BilingualText(
            "শহর (PMAY-U) ও গ্রাম (PMAY-G) এলাকার আবাস যোজনার যোগ্যতা, আবেদন ও স্ট্যাটাস যাচাই।",
            "Eligibility, application, and beneficiary status portals for PMAY Urban and Gramin."
        ),
        whatYouCanDo = listOf(
            BilingualText("PMAY Urban (2.0) যোগ্যতা ও আবেদন", "Check PMAY Urban 2.0 & apply"),
            BilingualText("PMAY Gramin বেনিফিশিয়ারি লিস্ট দেখা", "View PMAY Gramin beneficiary list"),
            BilingualText("আবেদনের স্ট্যাটাস ও কিস্তির তথ্য", "Track application & installment status")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("PMAY Urban পোর্টাল", "PMAY Urban Portal"),
                url = "https://pmaymis.gov.in",
                domain = "pmaymis.gov.in",
                note = BilingualText("শহরাঞ্চলের আবাস যোজনা আবেদন", "Official PMAY-U / 2.0 portal")
            ),
            PortalLink(
                label = BilingualText("PMAY Gramin পোর্টাল", "PMAY Gramin Portal"),
                url = "https://pmayg.nic.in",
                domain = "pmayg.nic.in",
                note = BilingualText("গ্রামীণ আবাস যোজনা তথ্য ও তালিকা", "Official rural housing portal")
            )
        ),
        steps = listOf(
            BilingualText(
                "শহরাঞ্চলের জন্য pmaymis.gov.in এবং গ্রামের জন্য pmayg.nic.in পোর্টাল খুলুন।",
                "Open pmaymis.gov.in for urban areas or pmayg.nic.in for rural areas."
            ),
            BilingualText(
                "আধার নম্বর দিয়ে যোগ্যতা যাচাই করুন এবং সঠিক ক্যাটাগরি নির্বাচন করুন।",
                "Check eligibility using your Aadhaar and choose the applicable category."
            ),
            BilingualText(
                "পরিবার, আয় ও ব্যাংক তথ্যসহ আবেদন জমা দিয়ে রেফারেন্স নম্বর সংরক্ষণ করুন।",
                "Submit family, income, and bank details, and save the reference number."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার কার্ড ও পরিবারের পরিচয়পত্র", "Aadhaar & family identity proofs"),
            BilingualText("আয়ের প্রমাণপত্র ও ব্যাংক অ্যাকাউন্ট", "Income proof & bank account"),
            BilingualText("জমির/বাসস্থানের নথি (প্রযোজ্য ক্ষেত্রে)", "Land/residence proof (if applicable)")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("স্থানীয় ও রাজ্য যাচাই সাপেক্ষে", "Subject to local & state verification"),
        tips = listOf(
            BilingualText(
                "তালিকায় নাম তোলা বা কিস্তির জন্য কাউকে কোনো ঘুষ বা অতিরিক্ত টাকা দেবেন না।",
                "Never pay unofficial fees to get listed or receive installments."
            )
        )
    ),
    DocumentGuide(
        id = "abc",
        category = DocCategory.DIGITAL,
        iconKey = "abc",
        title = BilingualText("ABC ও APAAR স্টুডেন্ট আইডি", "ABC & APAAR Student ID"),
        shortTitle = BilingualText("ABC / APAAR ID", "ABC / APAAR ID"),
        authority = BilingualText("শিক্ষা মন্ত্রক (Ministry of Education)", "Ministry of Education"),
        summary = BilingualText(
            "স্কুল, কলেজ ও বিশ্ববিদ্যালয়ের শিক্ষার্থীদের জন্য ডিজিটাল একাডেমিক ক্রেডিট ও APAAR কার্ড।",
            "Create Academic Bank of Credits (ABC) / APAAR ID to store verified educational credits."
        ),
        whatYouCanDo = listOf(
            BilingualText("১২ সংখ্যার ABC / APAAR ID তৈরি", "Create 12-digit ABC / APAAR ID"),
            BilingualText("কলেজ/বিশ্ববিদ্যালয়ের ক্রেডিট সংরক্ষণ", "Store academic credits securely"),
            BilingualText("DigiLocker থেকে আইডি ডাউনলোড", "Download card via DigiLocker")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("ABC অফিসিয়াল পোর্টাল", "ABC Official Portal"),
                url = "https://www.abc.gov.in",
                domain = "abc.gov.in",
                note = BilingualText("একাডেমিক ব্যাংক অব ক্রেডিটস ও APAAR তথ্য", "Official ABC & APAAR portal")
            )
        ),
        steps = listOf(
            BilingualText(
                "abc.gov.in পোর্টালে গিয়ে 'My Account' → 'Student' নির্বাচন করুন।",
                "Open abc.gov.in and select 'My Account' → 'Student'."
            ),
            BilingualText(
                "DigiLocker অ্যাকাউন্ট দিয়ে সাইন ইন করে আধার ও মোবাইল OTP যাচাই করুন।",
                "Sign in using DigiLocker and verify Aadhaar OTP."
            ),
            BilingualText(
                "আপনার স্কুল/কলেজ/বিশ্ববিদ্যালয় সিলেক্ট করে সাবমিট করলেই ABC / APAAR ID তৈরি হয়ে যাবে।",
                "Select your institution and submit to generate your ABC / APAAR ID."
            )
        ),
        requiredDocs = listOf(
            BilingualText("ছাত্র/ছাত্রীর আধার কার্ড ও মোবাইল নম্বর", "Student Aadhaar & mobile"),
            BilingualText("DigiLocker অ্যাকাউন্ট", "DigiLocker account"),
            BilingualText("প্রতিষ্ঠানের নাম ও রোল/রেজিস্ট্রেশন নম্বর", "Institution name & roll/reg number")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("তাৎক্ষণিক", "Instant"),
        tips = listOf(
            BilingualText(
                "আধারে থাকা নাম ও জন্মতারিখ স্কুল/কলেজের রেকর্ডের সাথে মিল থাকা দরকার।",
                "Ensure your name and DOB match between Aadhaar and school/college records."
            )
        )
    ),
    DocumentGuide(
        id = "indiapost",
        category = DocCategory.DIGITAL,
        iconKey = "indiapost",
        title = BilingualText("ইন্ডিয়া পোস্ট (স্পিড পোস্ট ও ট্র্যাকিং)", "India Post & Card Tracking"),
        shortTitle = BilingualText("ইন্ডিয়া পোস্ট", "India Post"),
        authority = BilingualText("ডাক বিভাগ, ভারত সরকার", "Department of Posts"),
        summary = BilingualText(
            "ডাকযোগে পাঠানো আধার, প্যান, পাসপোর্ট বা ভোটার কার্ড ট্র্যাক করা, পিন কোড ও পোস্ট অফিস খোঁজা।",
            "Track Aadhaar, PAN, Passport, or Voter cards sent by Speed Post, and find post offices."
        ),
        whatYouCanDo = listOf(
            BilingualText("Speed Post / Registered পার্সেল ট্র্যাকিং", "Track Speed Post / cards"),
            BilingualText("যেকোনো এলাকার পিন কোড ও পোস্ট অফিস খোঁজা", "Find PIN code & post office"),
            BilingualText("পোস্টাল চার্জ ও সময় হিসাব করা", "Calculate postage & delivery time")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("India Post অফিসিয়াল পোর্টাল", "India Post Official Portal"),
                url = "https://www.indiapost.gov.in",
                domain = "indiapost.gov.in",
                note = BilingualText("কনসাইনমেন্ট ট্র্যাকিং ও ডাক সেবা", "Track cards & postal services")
            )
        ),
        steps = listOf(
            BilingualText(
                "indiapost.gov.in খুলে 'Track N Trace' বা 'Track Consignment' বক্সে যান।",
                "Open indiapost.gov.in and locate the 'Track Consignment' box."
            ),
            BilingualText(
                "SMS-এ পাওয়া ১৩ অক্ষরের কনসাইনমেন্ট নম্বর (যেমন EB123456789IN) ও ক্যাপচা লিখুন।",
                "Enter your 13-character tracking number (e.g., EB123456789IN) and captcha."
            ),
            BilingualText(
                "'Track Now' চাপলেই আপনার কার্ডটি বর্তমানে কোন পোস্ট অফিসে আছে দেখা যাবে।",
                "Tap 'Track Now' to view live dispatch and delivery status."
            )
        ),
        requiredDocs = listOf(
            BilingualText("কনসাইনমেন্ট / ট্র্যাকিং নম্বর (SMS থেকে)", "Consignment / tracking number from SMS")
        ),
        feeInfo = BilingualText("ট্র্যাকিং সম্পূর্ণ বিনামূল্যে", "Tracking is Free"),
        processingTime = BilingualText("তাৎক্ষণিক স্ট্যাটাস", "Instant status lookup"),
        tips = listOf(
            BilingualText(
                "অনেক সরকারি কার্ড (পাসপোর্ট, প্যান, পিভিসি আধার) Speed Post-এ আসে—তাই SMS নম্বরটি রেখে দিন।",
                "Keep the Speed Post SMS number saved to track passports, PAN, and PVC Aadhaar cards."
            )
        )
    )
)
