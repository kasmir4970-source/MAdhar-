package com.example.data

val documentGuidesPart2: List<DocumentGuide> = listOf(
    DocumentGuide(
        id = "birth",
        category = DocCategory.CERTIFICATES,
        iconKey = "birth",
        title = BilingualText("জন্ম ও মৃত্যু শংসাপত্র (CRS)", "Birth & Death Certificate (CRS)"),
        shortTitle = BilingualText("জন্ম/মৃত্যু সনদ", "Birth/Death Cert"),
        authority = BilingualText("রেজিস্ট্রার জেনারেল অব ইন্ডিয়া (ORGI)", "ORGI / CRS"),
        summary = BilingualText(
            "সিভিল রেজিস্ট্রেশন সিস্টেম (CRS) এর মাধ্যমে জন্ম ও মৃত্যু নিবন্ধন এবং ডিজিটাল সনদ সংক্রান্ত তথ্য।",
            "Civil Registration System (CRS) guidance for registering births/deaths and downloading certificates."
        ),
        whatYouCanDo = listOf(
            BilingualText("জন্ম ও মৃত্যু নিবন্ধন (২১ দিনের মধ্যে)", "Birth & death reporting (within 21 days)"),
            BilingualText("ডিজিটাল সার্টিফিকেট ডাউনলোড", "Download registered certificate"),
            BilingualText("QR কোডসহ সনদ যাচাই", "Verify certificate authenticity")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("CRS অফিসিয়াল পোর্টাল", "CRS Official Portal"),
                url = "https://crsorgi.gov.in",
                domain = "crsorgi.gov.in",
                note = BilingualText("জাতীয় জন্ম ও মৃত্যু নিবন্ধন পোর্টাল", "National Civil Registration System")
            )
        ),
        steps = listOf(
            BilingualText(
                "crsorgi.gov.in পোর্টালে 'General Public Sign Up' থেকে অ্যাকাউন্ট তৈরি করুন (অথবা রাজ্যের পৌরসভা/পঞ্চায়েত পোর্টাল ব্যবহার করুন)।",
                "Sign up under General Public on crsorgi.gov.in (or use your state municipal/panchayat portal)."
            ),
            BilingualText(
                "হাসপাতালে জন্ম/মৃত্যু হলে সাধারণত হাসপাতাল থেকেই CRS-এ রিপোর্ট করা হয়।",
                "Hospital births and deaths are usually reported directly to CRS by the hospital."
            ),
            BilingualText(
                "বাড়িতে ঘটনা ঘটলে ২১ দিনের মধ্যে নিকটবর্তী রেজিস্ট্রারের কাছে আবেদন করতে হয়।",
                "For home events, report to the local registrar within 21 days of occurrence."
            ),
            BilingualText(
                "নিবন্ধন সম্পন্ন হলে পোর্টাল বা DigiLocker থেকে ডিজিটাল সার্টিফিকেট সংগ্রহ করুন।",
                "Once registered, download the digital certificate via the portal or DigiLocker."
            )
        ),
        requiredDocs = listOf(
            BilingualText("হাসপাতালের ডিসচার্জ সামারি / রিপোর্ট", "Hospital discharge summary / slip"),
            BilingualText("পিতামাতার আধার ও ঠিকানার প্রমাণ", "Parents' Aadhaar & address proof"),
            BilingualText("বিলম্ব হলে হলফনামা বা রেজিস্ট্রার নির্দেশিত নথি", "Affidavit / extra docs if delayed past 21 days")
        ),
        feeInfo = BilingualText(
            "২১ দিনের মধ্যে বিনামূল্যে (বিলম্ব হলে সামান্য সরকারি ফি)",
            "Free within 21 days (small late fee afterwards)"
        ),
        processingTime = BilingualText("আনুমানিক ৭–২১ দিন", "Approx. 7–21 days"),
        tips = listOf(
            BilingualText(
                "শিশুর নাম চূড়ান্ত করে রাখুন এবং পিতামাতার নামের বানান আধারের সাথে মিলিয়ে লিখুন।",
                "Check parents' name spelling carefully against Aadhaar before submission."
            )
        )
    ),
    DocumentGuide(
        id = "serviceplus",
        category = DocCategory.CERTIFICATES,
        iconKey = "serviceplus",
        title = BilingualText("জাতি, আয় ও বসবাসের শংসাপত্র", "Caste, Income & Domicile Cert"),
        shortTitle = BilingualText("আয়/জাতি সনদ", "Income/Caste Cert"),
        authority = BilingualText("ServicePlus / রাজ্য e-District", "ServicePlus / State e-District"),
        summary = BilingualText(
            "SC/ST/OBC জাতিগত শংসাপত্র, বার্ষিক আয়ের সনদ এবং স্থায়ী বসবাসের (Domicile) সনদ।",
            "Apply for SC/ST/OBC Caste, Income, and Domicile/Residence certificates online."
        ),
        whatYouCanDo = listOf(
            BilingualText("জাতিগত শংসাপত্র (SC/ST/OBC)", "Caste Certificate (SC/ST/OBC)"),
            BilingualText("বার্ষিক আয়ের শংসাপত্র (Income)", "Annual Income Certificate"),
            BilingualText("স্থায়ী বসবাসের সনদ (Domicile)", "Domicile / Residence Certificate"),
            BilingualText("রাজ্যভিত্তিক e-District সেবা খোঁজা", "Find state e-District services")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("ServicePlus জাতীয় পোর্টাল", "ServicePlus Portal"),
                url = "https://serviceonline.gov.in",
                domain = "serviceonline.gov.in",
                note = BilingualText("কেন্দ্রীয় ও রাজ্য অনলাইন সার্টিফিকেট সেবা", "Online citizen service delivery portal")
            )
        ),
        steps = listOf(
            BilingualText(
                "serviceonline.gov.in ওয়েবসাইটে গিয়ে 'Register' বা লগইন করুন।",
                "Open serviceonline.gov.in and register or sign in."
            ),
            BilingualText(
                "'Apply for Services' → 'View all available services' থেকে আপনার রাজ্য ও সনদের নাম খুঁজুন।",
                "Select 'Apply for Services' and search your state and required certificate."
            ),
            BilingualText(
                "ফর্ম পূরণ করে প্রয়োজনীয় প্রমাণপত্র আপলোড ও সাবমিট করুন।",
                "Fill out the form, upload required proofs, and submit."
            ),
            BilingualText(
                "আবেদনের স্ট্যাটাস ট্র্যাক করে অনুমোদন হলে ডিজিটাল সনদ ডাউনলোড করুন।",
                "Track application status and download the signed certificate once approved."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার / ভোটার / রেশন কার্ড", "Aadhaar / Voter ID / Ration Card"),
            BilingualText("পাসপোর্ট সাইজ ছবি ও ঠিকানার প্রমাণ", "Passport photo & address proof"),
            BilingualText("বেতন স্লিপ / আইটিআর (আয়ের সনদের জন্য) বা পারিবারিক সনদ (জাতির জন্য)", "Salary/ITR (Income) or family proof (Caste)")
        ),
        feeInfo = BilingualText(
            "রাজ্যভেদে বিনামূল্যে বা ন্যূনতম সরকারি ফি",
            "Free or nominal prescribed state fee"
        ),
        processingTime = BilingualText("সাধারণত ১৫–৩০ দিন", "Typically 15–30 days"),
        tips = listOf(
            BilingualText(
                "পশ্চিমবঙ্গসহ কিছু রাজ্যের নিজস্ব e-District পোর্টালও আছে—serviceonline.gov.in বা india.gov.in থেকে সঠিক লিংক মিলিয়ে নিন।",
                "Many states run dedicated e-District portals linked via ServicePlus or india.gov.in."
            )
        )
    ),
    DocumentGuide(
        id = "eshram",
        category = DocCategory.WORK,
        iconKey = "eshram",
        title = BilingualText("ই-শ্রম কার্ড (e-Shram)", "e-Shram Card"),
        shortTitle = BilingualText("ই-শ্রম কার্ড", "e-Shram Card"),
        authority = BilingualText("শ্রম ও কর্মসংস্থান মন্ত্রক", "Ministry of Labour & Employment"),
        summary = BilingualText(
            "অসংগঠিত ক্ষেত্রের কর্মীদের জন্য ই-শ্রম রেজিস্ট্রেশন, UAN কার্ড তৈরি ও তথ্য আপডেট।",
            "Register unorganized sector workers, generate UAN e-Shram card, and update profile."
        ),
        whatYouCanDo = listOf(
            BilingualText("নতুন ই-শ্রম রেজিস্ট্রেশন", "New e-Shram registration"),
            BilingualText("UAN কার্ড ডাউনলোড", "Download UAN e-Shram card"),
            BilingualText("ঠিকানা, কাজ বা ব্যাংক তথ্য আপডেট", "Update address, job, or bank details")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("e-Shram অফিসিয়াল পোর্টাল", "e-Shram Official Portal"),
                url = "https://eshram.gov.in",
                domain = "eshram.gov.in",
                note = BilingualText("অসংগঠিত শ্রমিক নিবন্ধন ও ডাউনলোড", "Registration & card download")
            )
        ),
        steps = listOf(
            BilingualText(
                "eshram.gov.in ওয়েবসাইটে গিয়ে 'Register on e-Shram' ক্লিক করুন।",
                "Visit eshram.gov.in and click 'Register on e-Shram'."
            ),
            BilingualText(
                "আধার লিংকড মোবাইল নম্বর ও ক্যাপচা দিয়ে OTP যাচাই করুন।",
                "Enter your Aadhaar-linked mobile number, captcha, and verify OTP."
            ),
            BilingualText(
                "ঠিকানা, শিক্ষা, পেশা এবং ব্যাংক অ্যাকাউন্টের তথ্য পূরণ করে সাবমিট করুন।",
                "Complete your address, education, occupation, and bank account details."
            ),
            BilingualText(
                "সব তথ্য যাচাই শেষে সাথে সাথে আপনার ডিজিটাল ই-শ্রম কার্ড ডাউনলোড করতে পারবেন।",
                "Submit to instantly view and download your digital e-Shram UAN card."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার কার্ড (মোবাইল নম্বর লিংকসহ)", "Aadhaar Card (with linked mobile)"),
            BilingualText("সক্রিয় ব্যাংক অ্যাকাউন্ট ও IFSC কোড", "Active bank account & IFSC code"),
            BilingualText("বয়স ১৬–৫৯ বছরের মধ্যে হতে হবে", "Applicant age must be 16–59 years")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("তাৎক্ষণিক", "Instant"),
        tips = listOf(
            BilingualText(
                "EPFO বা ESIC সদস্যরা ই-শ্রম কার্ডের জন্য যোগ্য নন।",
                "EPFO and ESIC active members are not eligible for e-Shram."
            )
        )
    ),
    DocumentGuide(
        id = "udyam",
        category = DocCategory.WORK,
        iconKey = "udyam",
        title = BilingualText("উদ্যম MSME রেজিস্ট্রেশন", "Udyam MSME Registration"),
        shortTitle = BilingualText("উদ্যম MSME", "Udyam MSME"),
        authority = BilingualText("MSME মন্ত্রক", "Ministry of MSME"),
        summary = BilingualText(
            "ছোট, মাঝারি ও কুটির ব্যবসার জন্য সরকারি উদ্যম (MSME) নিবন্ধন ও ডিজিটাল সনদ।",
            "Official online registration and certificate for micro, small, and medium enterprises."
        ),
        whatYouCanDo = listOf(
            BilingualText("নতুন ব্যবসার উদ্যম নিবন্ধন", "New enterprise Udyam registration"),
            BilingualText("উদ্যম সার্টিফিকেট প্রিন্ট ও যাচাই", "Print & verify Udyam certificate"),
            BilingualText("ব্যবসার তথ্য আপডেট", "Update business details")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("Udyam Registration পোর্টাল", "Udyam Registration Portal"),
                url = "https://udyamregistration.gov.in",
                domain = "udyamregistration.gov.in",
                note = BilingualText("সরাসরি সরকারি MSME নিবন্ধন (কোনো ফি নেই)", "Official zero-fee MSME portal")
            )
        ),
        steps = listOf(
            BilingualText(
                "udyamregistration.gov.in খুলে 'For New Entrepreneurs who are not Registered yet as MSME' ক্লিক করুন।",
                "Open udyamregistration.gov.in and select 'For New Entrepreneurs'."
            ),
            BilingualText(
                "আধার নম্বর ও নাম দিয়ে OTP যাচাই করুন এবং পরে প্যান নম্বর যাচাই সম্পন্ন করুন।",
                "Verify Aadhaar with OTP, then validate your PAN details."
            ),
            BilingualText(
                "ব্যবসার ঠিকানা, NIC কোড (কাজের ধরন), কর্মচারী ও বিনিয়োগের তথ্য লিখুন।",
                "Fill in business address, NIC activity code, employee count, and bank details."
            ),
            BilingualText(
                "ফাইনাল সাবমিট করলে ইমেইলে ও পোর্টালে ডিজিটাল উদ্যম সনদ পাওয়া যাবে।",
                "Submit to receive your Udyam registration number and downloadable certificate."
            )
        ),
        requiredDocs = listOf(
            BilingualText("মালিকের আধার কার্ড ও প্যান কার্ড", "Proprietor's Aadhaar & PAN"),
            BilingualText("ব্যবসার ব্যাংক অ্যাকাউন্ট নম্বর ও IFSC", "Business bank account & IFSC"),
            BilingualText("ব্যবসার ঠিকানা ও GST নম্বর (প্রযোজ্য ক্ষেত্রে)", "Business address & GSTIN (if applicable)")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে (কোনো দালাল/ফি লাগে না)", "Completely Free (No fee)"),
        processingTime = BilingualText("তাৎক্ষণিক রেজিস্ট্রেশন নম্বর ও দ্রুত সনদ", "Instant number & quick certificate"),
        tips = listOf(
            BilingualText(
                "সতর্কতা: অনেক বেসরকারি ওয়েবসাইট উদ্যম নিবন্ধনের নামে ফি চায়—সর্বদা .gov.in ডোমেইন দেখে আবেদন করুন।",
                "Beware of lookalike private sites charging fees—always verify the .gov.in domain."
            )
        )
    ),
    DocumentGuide(
        id = "gst",
        category = DocCategory.WORK,
        iconKey = "gst",
        title = BilingualText("GST রেজিস্ট্রেশন ও পোর্টাল", "GST Registration & Portal"),
        shortTitle = BilingualText("GST পোর্টাল", "GST Portal"),
        authority = BilingualText("GST Network (CBIC)", "GST Network"),
        summary = BilingualText(
            "ব্যবসার নতুন GST নম্বর (GSTIN) আবেদন, সার্টিফিকেট ডাউনলোড ও রিটার্ন দাখিল।",
            "Register a business for GSTIN, download GST certificate, and file returns online."
        ),
        whatYouCanDo = listOf(
            BilingualText("নতুন GST নিবন্ধন আবেদন", "New GST registration"),
            BilingualText("GSTIN যাচাই (Search Taxpayer)", "Verify any GSTIN"),
            BilingualText("রিটার্ন ফাইল ও সার্টিফিকেট ডাউনলোড", "File returns & download certificate")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("GST অফিসিয়াল পোর্টাল", "GST Official Portal"),
                url = "https://www.gst.gov.in",
                domain = "gst.gov.in",
                note = BilingualText("নিবন্ধন, লগইন ও ট্যাক্সপেয়ার যাচাই", "Registration, login & taxpayer search")
            )
        ),
        steps = listOf(
            BilingualText(
                "gst.gov.in এ গিয়ে 'Services' → 'Registration' → 'New Registration' নির্বাচন করুন।",
                "Go to gst.gov.in → Services → Registration → New Registration."
            ),
            BilingualText(
                "Part A পূরণ করে ইমেইল ও মোবাইলে আসা OTP দিয়ে TRN (Temporary Reference Number) পান।",
                "Complete Part A with OTP verification to receive your TRN."
            ),
            BilingualText(
                "TRN দিয়ে লগইন করে Part B-তে ব্যবসার তথ্য, ঠিকানা, ব্যাংক ও নথি আপলোড করুন।",
                "Login with TRN and complete Part B with business, bank, and proof uploads."
            ),
            BilingualText(
                "EVC/DSC দিয়ে সাবমিট করার পর ARN দিয়ে স্ট্যাটাস দেখুন।",
                "Submit using EVC/DSC and track your application using the ARN."
            )
        ),
        requiredDocs = listOf(
            BilingualText("প্যান কার্ড ও আধার কার্ড", "PAN & Aadhaar Card"),
            BilingualText("ব্যবসার ঠিকানার প্রমাণ (বিদ্যুৎ বিল / ভাড়ার চুক্তি)", "Business address proof (Utility Bill / Rent Agreement)"),
            BilingualText("ব্যাংক পাসবুক/চেক ও পাসপোর্ট সাইজ ছবি", "Bank proof / cancelled cheque & photo")
        ),
        feeInfo = BilingualText("সরকারি পোর্টালে নিবন্ধন বিনামূল্যে", "Government registration is Free"),
        processingTime = BilingualText("সাধারণত ৭–১৫ কার্যদিবস", "Typically 7–15 working days"),
        tips = listOf(
            BilingualText(
                "আবেদনের আগে যেকোনো ব্যবসার GSTIN সত্যতা 'Search Taxpayer' থেকে যাচাই করতে পারবেন।",
                "Use 'Search Taxpayer' anytime to verify the authenticity of a business GSTIN."
            )
        )
    ),
    DocumentGuide(
        id = "epfo",
        category = DocCategory.WORK,
        iconKey = "epfo",
        title = BilingualText("EPFO / UAN ও PF পাসবুক", "EPFO / UAN & PF Passbook"),
        shortTitle = BilingualText("EPFO / PF", "EPFO / PF"),
        authority = BilingualText("EPFO (শ্রম মন্ত্রক)", "EPFO, Govt of India"),
        summary = BilingualText(
            "UAN অ্যাক্টিভেশন, PF পাসবুক চেক, KYC আপডেট, PF তোলা ও ট্রান্সফার সেবা।",
            "Activate UAN, view PF passbook, update KYC, transfer accounts, and file withdrawal claims."
        ),
        whatYouCanDo = listOf(
            BilingualText("UAN অ্যাক্টিভেশন ও লগইন", "Activate UAN & member login"),
            BilingualText("PF ব্যালেন্স ও পাসবুক দেখা", "Check PF balance & passbook"),
            BilingualText("আধার ও ব্যাংক KYC আপডেট", "Update Aadhaar & bank KYC"),
            BilingualText("PF ট্রান্সফার ও অনলাইন ক্লেইম", "Transfer PF & submit claims")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("EPFO মেম্বার পোর্টাল", "EPFO Member Portal"),
                url = "https://unifiedportal-mem.epfindia.gov.in",
                domain = "unifiedportal-mem.epfindia.gov.in",
                note = BilingualText("UAN লগইন, KYC ও ক্লেইম", "UAN login, KYC & claims")
            ),
            PortalLink(
                label = BilingualText("EPFO মূল ওয়েবসাইট", "EPFO Main Website"),
                url = "https://www.epfindia.gov.in",
                domain = "epfindia.gov.in",
                note = BilingualText("সদস্য পাসবুক ও অফিসিয়াল নোটিশ", "Passbook link & official updates")
            )
        ),
        steps = listOf(
            BilingualText(
                "unifiedportal-mem.epfindia.gov.in এ গিয়ে প্রথমবার হলে 'Activate UAN' ক্লিক করুন।",
                "Visit unifiedportal-mem.epfindia.gov.in and select 'Activate UAN' if new."
            ),
            BilingualText(
                "UAN, আধার নম্বর, নাম, জন্মতারিখ ও মোবাইল নম্বর দিয়ে OTP যাচাই করে পাসওয়ার্ড তৈরি করুন।",
                "Verify UAN, Aadhaar, DOB, and mobile via OTP to generate your password."
            ),
            BilingualText(
                "লগইন করার পর 'Manage → KYC' থেকে ব্যাংক ও প্যান লিংক যাচাই করুন।",
                "After signing in, verify bank and PAN KYC under Manage → KYC."
            ),
            BilingualText(
                "পাসবুক দেখার জন্য epfindia.gov.in অথবা UMANG অ্যাপের EPFO সেবা ব্যবহার করুন।",
                "Check your PF passbook via epfindia.gov.in or inside the UMANG portal."
            )
        ),
        requiredDocs = listOf(
            BilingualText("সক্রিয় UAN নম্বর", "Active UAN number"),
            BilingualText("আধার কার্ড (মোবাইল লিংকসহ)", "Aadhaar Card (linked mobile)"),
            BilingualText("ব্যাংক অ্যাকাউন্ট ও প্যান কার্ড", "Bank account & PAN Card")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("পাসবুক তাৎক্ষণিক · ক্লেইম সাধারণত ৭–২০ দিন", "Instant passbook · Claims 7–20 days"),
        tips = listOf(
            BilingualText(
                "নিরাপত্তার জন্য নিয়মিত পাসওয়ার্ড পরিবর্তন করুন এবং OTP কারো সাথে শেয়ার করবেন না।",
                "Update your password periodically and never share EPFO OTPs with anyone."
            )
        )
    ),
    DocumentGuide(
        id = "pmkisan",
        category = DocCategory.DIGITAL,
        iconKey = "pmkisan",
        title = BilingualText("PM-KISAN সম্মান নিধি", "PM-KISAN Samman Nidhi"),
        shortTitle = BilingualText("PM-KISAN", "PM-KISAN"),
        authority = BilingualText("কৃষি ও কৃষক কল্যাণ মন্ত্রক", "Ministry of Agriculture"),
        summary = BilingualText(
            "নতুন কৃষক নিবন্ধন, আধার e-KYC, কিস্তির পেমেন্ট স্ট্যাটাস ও বেনিফিশিয়ারি লিস্ট যাচাই।",
            "New farmer registration, Aadhaar e-KYC, installment status, and beneficiary list lookup."
        ),
        whatYouCanDo = listOf(
            BilingualText("নতুন কৃষক নিবন্ধন", "New farmer registration"),
            BilingualText("বাধ্যতামূলক আধার e-KYC", "Complete Aadhaar e-KYC"),
            BilingualText("কিস্তির স্ট্যাটাস দেখা (Know Your Status)", "Check installment status"),
            BilingualText("গ্রামের বেনিফিশিয়ারি তালিকা দেখা", "View village beneficiary list")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("PM-KISAN অফিসিয়াল পোর্টাল", "PM-KISAN Official Portal"),
                url = "https://pmkisan.gov.in",
                domain = "pmkisan.gov.in",
                note = BilingualText("নিবন্ধন, e-KYC ও কিস্তির তথ্য", "Registration, e-KYC & status")
            )
        ),
        steps = listOf(
            BilingualText(
                "pmkisan.gov.in ওয়েবসাইটে 'Farmers Corner' অংশে যান।",
                "Open pmkisan.gov.in and navigate to the 'Farmers Corner' section."
            ),
            BilingualText(
                "নতুন আবেদনের জন্য 'New Farmer Registration' সিলেক্ট করে আধার ও মোবাইল OTP যাচাই করুন।",
                "Click 'New Farmer Registration' and verify your Aadhaar & mobile OTP."
            ),
            BilingualText(
                "জমির খতিয়ান/দাগ নম্বর ও ব্যাংক তথ্য নির্ভুলভাবে দিয়ে সাবমিট করুন।",
                "Submit accurate land record details and bank account info."
            ),
            BilingualText(
                "ইতিমধ্যে নিবন্ধিত হলে নিয়মিত 'e-KYC' এবং 'Know Your Status' চেক করুন।",
                "Existing beneficiaries can complete 'e-KYC' and check 'Know Your Status'."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার কার্ড ও মোবাইল নম্বর", "Aadhaar Card & mobile number"),
            BilingualText("জমির মালিকানার কাগজপত্র (খতিয়ান/দলিল)", "Land ownership records"),
            BilingualText("আধার লিংকড ব্যাংক অ্যাকাউন্ট", "Aadhaar-seeded bank account")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("রাজ্য ও জেলা যাচাইয়ের পর অনুমোদন", "Approval post state/district verification"),
        tips = listOf(
            BilingualText(
                "সময়োপযোগী কিস্তি পেতে ব্যাংক অ্যাকাউন্টে DBT (Direct Benefit Transfer) চালু আছে কিনা যাচাই করুন।",
                "Ensure Aadhaar DBT seeding is active on your bank account for smooth transfers."
            )
        ),
        helpline = "1800-180-1551"
    ),
    DocumentGuide(
        id = "scholarship",
        category = DocCategory.DIGITAL,
        iconKey = "scholarship",
        title = BilingualText("ন্যাশনাল স্কলারশিপ পোর্টাল (NSP)", "National Scholarship Portal (NSP)"),
        shortTitle = BilingualText("NSP স্কলারশিপ", "NSP Scholarship"),
        authority = BilingualText("ভারত সরকার (MeitY)", "Govt of India (NSP)"),
        summary = BilingualText(
            "স্কুল, কলেজ ও উচ্চশিক্ষার কেন্দ্রীয় ও রাজ্য বৃত্তির জন্য OTR নিবন্ধন ও অনলাইন আবেদন।",
            "One-Time Registration (OTR) and online applications for central & state scholarships."
        ),
        whatYouCanDo = listOf(
            BilingualText("One-Time Registration (OTR) তৈরি", "Complete One-Time Registration (OTR)"),
            BilingualText("নতুন বৃত্তি আবেদন ও রিনিউয়াল", "Apply fresh or renew scholarships"),
            BilingualText("প্রতিষ্ঠান ও স্কলারশিপ স্ট্যাটাস যাচাই", "Track institute & payment status")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("NSP অফিসিয়াল পোর্টাল", "NSP Official Portal"),
                url = "https://scholarships.gov.in",
                domain = "scholarships.gov.in",
                note = BilingualText("OTR নিবন্ধন ও সকল বৃত্তির আবেদন", "OTR & all scholarship applications")
            )
        ),
        steps = listOf(
            BilingualText(
                "scholarships.gov.in পোর্টালে 'Students' সেকশনে গিয়ে প্রথমে One-Time Registration (OTR) সম্পন্ন করুন।",
                "Visit scholarships.gov.in → Students and complete your One-Time Registration (OTR)."
            ),
            BilingualText(
                "আধার OTP ও e-KYC সম্পন্ন করে আপনার OTR নম্বর পান।",
                "Complete Aadhaar OTP & e-KYC to generate your unique OTR number."
            ),
            BilingualText(
                "যোগ্য স্কিম বেছে নিয়ে স্কুল/কলেজ ও ব্যাংক তথ্যসহ আবেদন ফর্ম সাবমিট করুন।",
                "Select your eligible scheme and submit institute, academic, and bank details."
            ),
            BilingualText(
                "সময়ে সময়ে নিজের স্কুল/কলেজ থেকে ফর্ম ভেরিফিকেশন হয়েছে কিনা পোর্টালে চেক করুন।",
                "Track your institute verification and disbursement progress online."
            )
        ),
        requiredDocs = listOf(
            BilingualText("ছাত্র/ছাত্রীর আধার কার্ড", "Student's Aadhaar Card"),
            BilingualText("পূর্ববর্তী পরীক্ষার মার্কশিট ও ভর্তির রসিদ", "Previous marksheet & admission receipt"),
            BilingualText("পারিবারিক আয় ও জাতিগত শংসাপত্র (প্রযোজ্য ক্ষেত্রে)", "Income & caste certificate (if required)"),
            BilingualText("ব্যাংক পাসবুক (DBT সক্রিয়)", "Bank passbook (DBT enabled)")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("প্রতিষ্ঠান ও সরকারি যাচাই শেষে বিতরণ", "Disbursed after institute & dept verification"),
        tips = listOf(
            BilingualText(
                "শেষ তারিখের আগেই আবেদন সাবমিট করুন এবং আপনার স্কুল/কলেজে হার্ডকপি জমা দিন।",
                "Apply well before deadlines and confirm institute-level verification promptly."
            )
        )
    ),
    DocumentGuide(
        id = "digilocker",
        category = DocCategory.DIGITAL,
        iconKey = "digilocker",
        title = BilingualText("ডিজিলকার (DigiLocker)", "DigiLocker"),
        shortTitle = BilingualText("ডিজিলকার", "DigiLocker"),
        authority = BilingualText("ইলেকট্রনিক্স ও আইটি মন্ত্রক (MeitY)", "MeitY, Govt of India"),
        summary = BilingualText(
            "আধার, প্যান, ড্রাইভিং লাইসেন্স, RC ও মার্কশিটের আইনত বৈধ ডিজিটাল কপি নিরাপদে সংরক্ষণ।",
            "Store and fetch legally valid digital copies of Aadhaar, PAN, DL, RC, and marksheets."
        ),
        whatYouCanDo = listOf(
            BilingualText("ডিজিটাল আধার, প্যান, ভোটার ও DL আনা", "Fetch digital Aadhaar, PAN, DL & RC"),
            BilingualText("বোর্ড ও বিশ্ববিদ্যালয়ের মার্কশিট ডাউনলোড", "Access CBSE/state marksheets"),
            BilingualText("ব্যক্তিগত কাগজপত্র নিরাপদ ক্লাউডে রাখা", "Store scanned documents securely")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("DigiLocker অফিসিয়াল পোর্টাল", "DigiLocker Official Portal"),
                url = "https://www.digilocker.gov.in",
                domain = "digilocker.gov.in",
                note = BilingualText("ডিজিটাল ডকুমেন্ট ওয়ালেট ও অ্যাকাউন্ট", "Digital document wallet & sign-in")
            )
        ),
        steps = listOf(
            BilingualText(
                "digilocker.gov.in ওয়েবসাইটে গিয়ে 'Sign Up' এ ক্লিক করুন।",
                "Go to digilocker.gov.in and click 'Sign Up'."
            ),
            BilingualText(
                "নাম, জন্মতারিখ ও মোবাইল নম্বর দিয়ে একটি ৬ সংখ্যার Security PIN তৈরি করুন।",
                "Enter your name, DOB, and mobile number, then set a 6-digit Security PIN."
            ),
            BilingualText(
                "আধার নম্বর OTP দিয়ে যাচাই করে 'Search Documents' থেকে আপনার কার্ড ও মার্কশিট ফেচ করুন।",
                "Verify Aadhaar via OTP, then use 'Search Documents' to fetch official cards."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার কার্ড ও মোবাইল নম্বর", "Aadhaar Card & mobile number"),
            BilingualText("নথি ফেচ করার জন্য প্যান / DL / রোল নম্বর", "PAN / DL / Roll number to fetch records")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("তাৎক্ষণিক", "Instant"),
        tips = listOf(
            BilingualText(
                "IT Act অনুযায়ী DigiLocker-এর 'Issued Documents' ফোল্ডারে থাকা নথি আসলের সমতুল্য।",
                "Documents inside 'Issued Documents' are legally equivalent to physical originals."
            )
        )
    ),
    DocumentGuide(
        id = "umang",
        category = DocCategory.DIGITAL,
        iconKey = "umang",
        title = BilingualText("UMANG ও ন্যাশনাল পোর্টাল", "UMANG & National Portal"),
        shortTitle = BilingualText("UMANG / India.gov", "UMANG / India.gov"),
        authority = BilingualText("ভারত সরকার (NeGD / NIC)", "Govt of India (NeGD / NIC)"),
        summary = BilingualText(
            "একই পোর্টালে শত শত কেন্দ্রীয় ও রাজ্য সরকারি সেবা খোঁজা, বিল পেমেন্ট ও EPFO/রেশন সেবা।",
            "Discover hundreds of central and state government services, schemes, and portals in one place."
        ),
        whatYouCanDo = listOf(
            BilingualText("UMANG ওয়েব পোর্টালে সরকারি সেবা ব্যবহার", "Access unified govt services via UMANG"),
            BilingualText("india.gov.in থেকে যেকোনো রাজ্য পোর্টাল খোঁজা", "Find any central or state service"),
            BilingualText("গ্যাস বুকিং, EPFO, পাসপোর্ট ও পেনশন সেবা", "Gas booking, EPFO, pension & more")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("UMANG ওয়েব পোর্টাল", "UMANG Web Portal"),
                url = "https://web.umang.gov.in",
                domain = "web.umang.gov.in",
                note = BilingualText("একীভূত সরকারি অনলাইন সেবা", "Unified government e-services")
            ),
            PortalLink(
                label = BilingualText("National Portal of India", "National Portal of India"),
                url = "https://www.india.gov.in",
                domain = "india.gov.in",
                note = BilingualText("ভারতের সকল সরকারি ওয়েবসাইটের ডিরেক্টরি", "Official directory of Indian govt sites")
            )
        ),
        steps = listOf(
            BilingualText(
                "web.umang.gov.in খুলে মোবাইল নম্বর ও OTP দিয়ে লগইন করুন।",
                "Open web.umang.gov.in and log in using your mobile number and OTP."
            ),
            BilingualText(
                "সার্চ বারে যেকোনো সেবা (যেমন EPFO, DigiLocker, My Ration) লিখে সরাসরি ব্যবহার করুন।",
                "Search any service (like EPFO, DigiLocker, My Ration) directly from the dashboard."
            ),
            BilingualText(
                "অন্য কোনো রাজ্য বা দপ্তরের অফিসিয়াল ওয়েবসাইট খুঁজতে india.gov.in ব্যবহার করুন।",
                "Use india.gov.in whenever you need to verify an unfamiliar state or ministry URL."
            )
        ),
        requiredDocs = listOf(
            BilingualText("সক্রিয় মোবাইল নম্বর", "Active mobile number"),
            BilingualText("নির্দিষ্ট সেবার জন্য সংশ্লিষ্ট নথি নম্বর (UAN / আধার ইত্যাদি)", "Relevant ID number per chosen service")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("তাৎক্ষণিক অ্যাক্সেস", "Instant access"),
        tips = listOf(
            BilingualText(
                "যেকোনো ওয়েবসাইটে তথ্য দেওয়ার আগে ঠিকানার শেষে .gov.in বা .nic.in আছে কিনা দেখে নিন।",
                "Always confirm .gov.in or .nic.in in the address bar before entering personal details."
            )
        )
    )
)
