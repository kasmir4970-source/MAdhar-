package com.example.data

val documentGuidesPart1: List<DocumentGuide> = listOf(
    DocumentGuide(
        id = "aadhaar",
        category = DocCategory.IDENTITY,
        iconKey = "aadhaar",
        title = BilingualText("আধার কার্ড ও ই-আধার", "Aadhaar Card & e-Aadhaar"),
        shortTitle = BilingualText("আধার কার্ড", "Aadhaar Card"),
        authority = BilingualText("UIDAI (ইউআইডিএআই)", "UIDAI"),
        summary = BilingualText(
            "নতুন আধার এনরোলমেন্ট কেন্দ্র খোঁজা, ঠিকানা আপডেট, পিভিসি কার্ড অর্ডার এবং ই-আধার ডাউনলোড।",
            "Locate enrollment centers, update address online, order PVC card, and download e-Aadhaar."
        ),
        whatYouCanDo = listOf(
            BilingualText("ই-আধার (PDF) ডাউনলোড", "Download e-Aadhaar PDF"),
            BilingualText("ঠিকানা ও ডকুমেন্ট আপডেট", "Update address & documents"),
            BilingualText("আধার পিভিসি কার্ড অর্ডার", "Order Aadhaar PVC card"),
            BilingualText("নিকটবর্তী আধার কেন্দ্র খোঁজা", "Find nearest enrollment center")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("myAadhaar পোর্টাল", "myAadhaar Portal"),
                url = "https://myaadhaar.uidai.gov.in",
                domain = "myaadhaar.uidai.gov.in",
                note = BilingualText("লগইন, ঠিকানা আপডেট ও ডাউনলোড", "Login, updates & download")
            ),
            PortalLink(
                label = BilingualText("UIDAI মূল ওয়েবসাইট", "UIDAI Main Website"),
                url = "https://uidai.gov.in",
                domain = "uidai.gov.in",
                note = BilingualText("অফিসিয়াল তথ্য ও এনরোলমেন্ট নির্দেশিকা", "Official guidelines & centers")
            )
        ),
        steps = listOf(
            BilingualText(
                "নতুন আধার কার্ডের জন্য myaadhaar.uidai.gov.in বা uidai.gov.in থেকে নিকটবর্তী Aadhaar Seva Kendra খুঁজুন।",
                "For a new Aadhaar card, locate your nearest Aadhaar Seva Kendra via uidai.gov.in."
            ),
            BilingualText(
                "মূল পরিচয়পত্র ও ঠিকানার প্রমাণপত্র নিয়ে কেন্দ্রে গিয়ে বায়োমেট্রিক (আঙুলের ছাপ ও চোখের মণি) ও ছবি দিন।",
                "Visit the center with original PoI/PoA documents to submit biometrics and photograph."
            ),
            BilingualText(
                "আবেদনের পর পাওয়া এনরোলমেন্ট স্লিপ (EID) সংরক্ষণ করুন। এটি দিয়ে অনলাইনে স্ট্যাটাস দেখা যায়।",
                "Keep the Enrollment Slip (EID) safe to track your application status online."
            ),
            BilingualText(
                "ঠিকানা আপডেট বা ই-আধার ডাউনলোডের জন্য myAadhaar পোর্টালে আধার নম্বর ও OTP দিয়ে লগইন করুন।",
                "For address updates or e-Aadhaar download, sign in to myAadhaar using Aadhaar number and OTP."
            )
        ),
        requiredDocs = listOf(
            BilingualText("পরিচয়পত্র (পাসপোর্ট / প্যান / ভোটার কার্ড)", "Proof of Identity (Passport / PAN / Voter ID)"),
            BilingualText("ঠিকানার প্রমাণ (রেশন কার্ড / বিদ্যুৎ বিল / ব্যাংক পাসবুক)", "Proof of Address (Ration Card / Utility Bill / Bank Passbook)"),
            BilingualText("জন্মতারিখের প্রমাণ (জন্ম সনদ / মাধ্যমিক অ্যাডমিট)", "Proof of DOB (Birth Certificate / SSLC Certificate)"),
            BilingualText("চালু মোবাইল নম্বর (OTP পাওয়ার জন্য)", "Active mobile number (for OTP)")
        ),
        feeInfo = BilingualText(
            "নতুন আধার: বিনামূল্যে · অনলাইন পিভিসি কার্ড: ₹৫০",
            "New Aadhaar: Free · PVC Card: ₹50"
        ),
        processingTime = BilingualText("আনুমানিক ১৫–৩০ দিন", "Approx. 15–30 days"),
        tips = listOf(
            BilingualText(
                "ই-আধার PDF খুলতে পাসওয়ার্ড হলো আপনার নামের প্রথম ৪টি বড় হাতের অক্ষর এবং জন্মসাল।",
                "e-Aadhaar PDF password is the first 4 letters of your name (CAPITAL) + birth year."
            ),
            BilingualText(
                "কখনো অজানা কাউকে আধার OTP বা কপি শেয়ার করবেন না।",
                "Never share your Aadhaar OTP with unknown callers or unofficial websites."
            )
        ),
        helpline = "1947"
    ),
    DocumentGuide(
        id = "pan",
        category = DocCategory.IDENTITY,
        iconKey = "pan",
        title = BilingualText("প্যান কার্ড ও ইনস্ট্যান্ট ই-প্যান", "PAN Card & Instant e-PAN"),
        shortTitle = BilingualText("প্যান কার্ড", "PAN Card"),
        authority = BilingualText("আয়কর বিভাগ (Income Tax Dept)", "Income Tax Department"),
        summary = BilingualText(
            "আধার দিয়ে বিনামূল্যে ইনস্ট্যান্ট ই-প্যান তৈরি, নতুন ফিজিক্যাল প্যান আবেদন ও সংশোধন।",
            "Generate free Instant e-PAN with Aadhaar, apply for physical PAN card, or request corrections."
        ),
        whatYouCanDo = listOf(
            BilingualText("বিনামূল্যে ইনস্ট্যান্ট ই-প্যান তৈরি", "Get free Instant e-PAN"),
            BilingualText("প্যান-আধার লিংক স্ট্যাটাস যাচাই", "Check PAN-Aadhaar link status"),
            BilingualText("নতুন ফিজিক্যাল প্যান কার্ড আবেদন", "Apply for physical PAN card"),
            BilingualText("প্যান তথ্য সংশোধন ও রিপ্রিন্ট", "PAN correction & reprint")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("আয়কর ই-ফাইলিং পোর্টাল", "Income Tax e-Filing Portal"),
                url = "https://www.incometax.gov.in",
                domain = "incometax.gov.in",
                note = BilingualText("ইনস্ট্যান্ট ই-প্যান ও প্যান-আধার লিংক", "Instant e-PAN & Aadhaar linking")
            ),
            PortalLink(
                label = BilingualText("Protean (পূর্বতন NSDL)", "Protean (formerly NSDL)"),
                url = "https://www.protean-tinpan.com",
                domain = "protean-tinpan.com",
                note = BilingualText("ফিজিক্যাল প্যান আবেদন ও সংশোধন", "Physical PAN application & updates")
            ),
            PortalLink(
                label = BilingualText("UTIITSL পোর্টাল", "UTIITSL Portal"),
                url = "https://www.utiitsl.com",
                domain = "utiitsl.com",
                note = BilingualText("প্যান কার্ড সেবা ও ট্র্যাকিং", "PAN services & tracking")
            )
        ),
        steps = listOf(
            BilingualText(
                "আধারের সাথে মোবাইল নম্বর যুক্ত থাকলে incometax.gov.in পোর্টালে গিয়ে 'Instant e-PAN' নির্বাচন করুন।",
                "If your mobile number is linked with Aadhaar, select 'Instant e-PAN' on incometax.gov.in."
            ),
            BilingualText(
                "'Get New e-PAN' ক্লিক করে ১২ সংখ্যার আধার নম্বর দিন এবং OTP দিয়ে যাচাই সম্পন্ন করুন।",
                "Click 'Get New e-PAN', enter your 12-digit Aadhaar number, and verify via OTP."
            ),
            BilingualText(
                "তথ্য যাচাই করে সাবমিট করলে কিছুক্ষণের মধ্যেই ই-প্যান PDF ডাউনলোড করা যাবে।",
                "Confirm your Aadhaar details and submit; your e-PAN PDF will be ready to download shortly."
            ),
            BilingualText(
                "স্বাক্ষরসহ ফিজিক্যাল কার্ডের জন্য Protean (NSDL) বা UTIITSL পোর্টাল থেকে আবেদন করুন।",
                "For a physical card with signature, apply through Protean (NSDL) or UTIITSL portal."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার কার্ড (মোবাইল নম্বর লিংকসহ)", "Aadhaar Card (with linked mobile number)"),
            BilingualText("পাসপোর্ট সাইজ ছবি ও স্বাক্ষর (ফিজিক্যাল প্যানের জন্য)", "Passport photo & signature (for physical PAN)"),
            BilingualText("সক্রিয় ইমেইল আইডি", "Active email address")
        ),
        feeInfo = BilingualText(
            "ইনস্ট্যান্ট ই-প্যান: বিনামূল্যে · ফিজিক্যাল প্যান: সরকারি নির্ধারিত ফি (~₹১০৭)",
            "Instant e-PAN: Free · Physical PAN: Prescribed fee (~₹107)"
        ),
        processingTime = BilingualText("ই-প্যান: কয়েক মিনিট · ফিজিক্যাল: ১০–১৫ দিন", "e-PAN: Minutes · Physical: 10–15 days"),
        tips = listOf(
            BilingualText(
                "১৮ বছরের নিচে হলে মাইনর প্যানের জন্য পিতামাতার নথি ব্যবহার করে আবেদন করতে হয়।",
                "Minors under 18 must apply with parent/guardian details via Protean or UTIITSL."
            )
        )
    ),
    DocumentGuide(
        id = "voter",
        category = DocCategory.IDENTITY,
        iconKey = "voter",
        title = BilingualText("ভোটার কার্ড (EPIC / e-EPIC)", "Voter ID Card (EPIC / e-EPIC)"),
        shortTitle = BilingualText("ভোটার কার্ড", "Voter ID"),
        authority = BilingualText("ভারতের নির্বাচন কমিশন (ECI)", "Election Commission of India"),
        summary = BilingualText(
            "নতুন ভোটার তালিকাভুক্তি (Form 6), নাম বা ঠিকানা সংশোধন (Form 8) এবং ডিজিটাল e-EPIC ডাউনলোড।",
            "New voter registration (Form 6), corrections/shifting (Form 8), and e-EPIC download."
        ),
        whatYouCanDo = listOf(
            BilingualText("নতুন ভোটার কার্ডের আবেদন (Form 6)", "New voter application (Form 6)"),
            BilingualText("নাম, ছবি বা ঠিকানা সংশোধন (Form 8)", "Name, photo or address update (Form 8)"),
            BilingualText("ডিজিটাল e-EPIC কার্ড ডাউনলোড", "Download digital e-EPIC card"),
            BilingualText("ভোটার তালিকায় নাম ও বুথ খোঁজা", "Search name & polling station")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("Voters' Service Portal", "Voters' Service Portal"),
                url = "https://voters.eci.gov.in",
                domain = "voters.eci.gov.in",
                note = BilingualText("ভারতের নির্বাচন কমিশনের অফিসিয়াল পোর্টাল", "Official Election Commission portal")
            )
        ),
        steps = listOf(
            BilingualText(
                "voters.eci.gov.in ওয়েবসাইটে গিয়ে মোবাইল নম্বর দিয়ে সাইন আপ ও লগইন করুন।",
                "Open voters.eci.gov.in and sign up/login using your mobile number."
            ),
            BilingualText(
                "নতুন ভোটারের জন্য 'Form 6' এবং সংশোধন বা ঠিকানা পরিবর্তনের জন্য 'Form 8' বেছে নিন।",
                "Select 'Form 6' for new registration or 'Form 8' for corrections/shifting."
            ),
            BilingualText(
                "রাজ্য, জেলা, বিধানসভা কেন্দ্র, ব্যক্তিগত তথ্য, ছবি এবং প্রয়োজনীয় প্রমাণপত্র আপলোড করুন।",
                "Fill in your state, constituency, personal details, photo, and upload supporting proofs."
            ),
            BilingualText(
                "ফর্ম সাবমিট করার পর পাওয়া Reference Number দিয়ে BLO যাচাই ও স্ট্যাটাস ট্র্যাক করুন।",
                "Save the Reference Number to track BLO verification and application status."
            )
        ),
        requiredDocs = listOf(
            BilingualText("রঙিন পাসপোর্ট সাইজ ছবি", "Recent color passport photo"),
            BilingualText("বয়সের প্রমাণ (জন্ম সনদ / মাধ্যমিক সার্টিফিকেট / আধার)", "Age proof (Birth Cert / Class 10 / Aadhaar)"),
            BilingualText("ঠিকানার প্রমাণ (রেশন কার্ড / বিদ্যুৎ বিল / পাসপোর্ট)", "Address proof (Ration Card / Utility Bill / Passport)")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("আনুমানিক ১৫–৪৫ দিন (BLO যাচাই সাপেক্ষে)", "Approx. 15–45 days (subject to BLO verification)"),
        tips = listOf(
            BilingualText(
                "ভোটার কার্ডে আবেদন করতে ১৮ বছর বয়স পূর্ণ হতে হবে।",
                "Applicants must be at least 18 years old as of the qualifying date."
            )
        ),
        helpline = "1950"
    ),
    DocumentGuide(
        id = "passport",
        category = DocCategory.IDENTITY,
        iconKey = "passport",
        title = BilingualText("পাসপোর্ট সেবা", "Passport Seva"),
        shortTitle = BilingualText("পাসপোর্ট", "Passport"),
        authority = BilingualText("বিদেশ মন্ত্রক (MEA)", "Ministry of External Affairs"),
        summary = BilingualText(
            "নতুন পাসপোর্ট, রিনিউয়াল, Tatkaal আবেদন, অ্যাপয়েন্টমেন্ট বুকিং ও পুলিশ ভেরিফিকেশন ট্র্যাকিং।",
            "Fresh passport, renewal, Tatkaal booking, PSK appointment scheduling, and status tracking."
        ),
        whatYouCanDo = listOf(
            BilingualText("নতুন পাসপোর্ট ও রিনিউয়াল আবেদন", "Fresh passport & renewal"),
            BilingualText("PSK / POPSK অ্যাপয়েন্টমেন্ট বুকিং", "Book PSK / POPSK appointment"),
            BilingualText("পাসপোর্ট ফি ক্যালকুলেটর ও পেমেন্ট", "Fee calculation & online payment"),
            BilingualText("পুলিশ ভেরিফিকেশন ও ডিসপ্যাচ স্ট্যাটাস", "Track verification & dispatch")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("Passport Seva পোর্টাল", "Passport Seva Portal"),
                url = "https://www.passportindia.gov.in",
                domain = "passportindia.gov.in",
                note = BilingualText("অফিসিয়াল অনলাইন আবেদন ও অ্যাপয়েন্টমেন্ট", "Official online application & booking")
            )
        ),
        steps = listOf(
            BilingualText(
                "passportindia.gov.in এ 'New User Registration' করে আপনার নিকটবর্তী পাসপোর্ট অফিস বেছে নিন।",
                "Register on passportindia.gov.in and choose your nearest Passport Office."
            ),
            BilingualText(
                "লগইন করে 'Apply for Fresh Passport / Re-issue of Passport' ফর্মটি নির্ভুলভাবে পূরণ করুন।",
                "Sign in and accurately complete the Fresh Passport or Re-issue form."
            ),
            BilingualText(
                "অনলাইনে ফি জমা দিয়ে নিকটবর্তী PSK বা POPSK কেন্দ্রে অ্যাপয়েন্টমেন্ট স্লট বুক করুন।",
                "Pay the official fee online and schedule an appointment at a PSK/POPSK."
            ),
            BilingualText(
                "নির্ধারিত দিনে সব মূল নথিপত্র নিয়ে কেন্দ্রে যান; এরপর পুলিশ ভেরিফিকেশন শেষে ডাকযোগে পাসপোর্ট আসবে।",
                "Carry all original documents on appointment day; after police verification, it ships by post."
            )
        ),
        requiredDocs = listOf(
            BilingualText("ঠিকানার প্রমাণ (আধার / ভোটার / বিদ্যুৎ বিল / ব্যাংক স্টেটমেন্ট)", "Address proof (Aadhaar / Voter ID / Utility Bill)"),
            BilingualText("জন্মতারিখের প্রমাণ (জন্ম সনদ / মাধ্যমিক সার্টিফিকেট / প্যান)", "DOB proof (Birth Cert / Class 10 / PAN)"),
            BilingualText("শিক্ষাগত যোগ্যতার সনদ (Non-ECR ক্যাটাগরির জন্য)", "Education certificate (for Non-ECR category)"),
            BilingualText("অ্যাপয়েন্টমেন্ট রসিদ (SMS বা প্রিন্টআউট)", "Appointment receipt (SMS or printout)")
        ),
        feeInfo = BilingualText(
            "সাধারণ ৩৬ পাতা: ₹১,৫০০ · ৬০ পাতা: ₹২,০০০ (Tatkaal অতিরিক্ত)",
            "Normal 36 pages: ₹1,500 · 60 pages: ₹2,000 (Tatkaal extra)"
        ),
        processingTime = BilingualText("সাধারণ: ১৫–৩০ দিন · Tatkaal: ৩–৭ দিন", "Normal: 15–30 days · Tatkaal: 3–7 days"),
        tips = listOf(
            BilingualText(
                "ফর্মের নামের বানান ও জন্মতারিখ সব ডকুমেন্টের সাথে একদম মিল থাকা জরুরি।",
                "Ensure your name spelling and DOB match exactly across all supporting documents."
            )
        ),
        helpline = "1800-258-1800"
    ),
    DocumentGuide(
        id = "driving",
        category = DocCategory.TRANSPORT,
        iconKey = "driving",
        title = BilingualText("ড্রাইভিং লাইসেন্স (DL ও LL)", "Driving License (DL & LL)"),
        shortTitle = BilingualText("ড্রাইভিং লাইসেন্স", "Driving License"),
        authority = BilingualText("সড়ক পরিবহন মন্ত্রক (MoRTH)", "MoRTH / Parivahan"),
        summary = BilingualText(
            "লার্নার লাইসেন্স (LL), নতুন ড্রাইভিং লাইসেন্স, রিনিউয়াল ও ডুপ্লিকেট DL আবেদন।",
            "Learner's License (LL), permanent Driving License, renewal, and duplicate DL services."
        ),
        whatYouCanDo = listOf(
            BilingualText("লার্নার লাইসেন্স (LL) আবেদন ও টেস্ট", "Apply for Learner's License & test"),
            BilingualText("নতুন স্থায়ী ড্রাইভিং লাইসেন্স", "Apply for permanent Driving License"),
            BilingualText("লাইসেন্স রিনিউয়াল ও ঠিকানা পরিবর্তন", "DL renewal & address update"),
            BilingualText("আন্তর্জাতিক ড্রাইভিং পারমিট", "International Driving Permit")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("Sarathi Parivahan", "Sarathi Parivahan"),
                url = "https://sarathi.parivahan.gov.in",
                domain = "sarathi.parivahan.gov.in",
                note = BilingualText("ড্রাইভিং ও লার্নার লাইসেন্সের সরাসরি পোর্টাল", "Direct portal for LL & DL services")
            ),
            PortalLink(
                label = BilingualText("Parivahan Sewa মূল পোর্টাল", "Parivahan Sewa Home"),
                url = "https://parivahan.gov.in",
                domain = "parivahan.gov.in",
                note = BilingualText("সব পরিবহন ও RTO অনলাইন সেবা", "All transport & RTO online services")
            )
        ),
        steps = listOf(
            BilingualText(
                "sarathi.parivahan.gov.in খুলে আপনার রাজ্য নির্বাচন করুন।",
                "Open sarathi.parivahan.gov.in and select your state."
            ),
            BilingualText(
                "'Apply for Learner Licence' ক্লিক করে আধার e-KYC বা সাধারণ নিয়মে ফর্ম পূরণ ও নথি আপলোড করুন।",
                "Click 'Apply for Learner Licence', complete e-KYC/form details, and upload documents."
            ),
            BilingualText(
                "অনলাইনে ফি দিয়ে লার্নার টেস্ট (অনেক রাজ্যে বাড়ি থেকেই অনলাইনে) সম্পন্ন করুন।",
                "Pay the fee online and pass the Learner's License knowledge test."
            ),
            BilingualText(
                "LL পাওয়ার ৩০ দিন পর 'Apply for Driving Licence' করে RTO ড্রাইভিং টেস্টের স্লট বুক করুন।",
                "After 30 days of holding an LL, apply for DL and book your RTO driving test slot."
            )
        ),
        requiredDocs = listOf(
            BilingualText("বয়স ও ঠিকানার প্রমাণ (আধার / পাসপোর্ট / ভোটার কার্ড)", "Age & address proof (Aadhaar / Passport / Voter ID)"),
            BilingualText("পাসপোর্ট সাইজ ছবি ও স্বাক্ষর", "Passport photo & signature"),
            BilingualText("ফর্ম 1 / 1A মেডিকেল সার্টিফিকেট (প্রযোজ্য ক্ষেত্রে)", "Form 1 / 1A medical certificate (if applicable)")
        ),
        feeInfo = BilingualText(
            "রাজ্য ও গাড়ির ধরন অনুযায়ী আলাদা (অনলাইনে পরিশোধযোগ্য)",
            "Varies by state and vehicle class (payable online)"
        ),
        processingTime = BilingualText("LL: সাথে সাথে/কয়েক দিন · DL: টেস্টের পর ২–৪ সপ্তাহ", "LL: Quick · DL: 2–4 weeks post test"),
        tips = listOf(
            BilingualText(
                "অনেক রাজ্যে DigiLocker এবং mParivahan অ্যাপে রাখা ডিজিটাল DL বৈধ বলে গণ্য হয়।",
                "Digital DL saved in DigiLocker/mParivahan is widely accepted across India."
            )
        )
    ),
    DocumentGuide(
        id = "vahan",
        category = DocCategory.TRANSPORT,
        iconKey = "vahan",
        title = BilingualText("গাড়ির RC ও Vahan সেবা", "Vehicle RC & Vahan Services"),
        shortTitle = BilingualText("গাড়ির RC", "Vehicle RC"),
        authority = BilingualText("সড়ক পরিবহন মন্ত্রক (MoRTH)", "MoRTH / Parivahan"),
        summary = BilingualText(
            "গাড়ির রেজিস্ট্রেশন সার্টিফিকেট (RC), মালিকানা পরিবর্তন, রোড ট্যাক্স ও NOC আবেদন।",
            "Registration Certificate (RC), ownership transfer, road tax payment, NOC & permit services."
        ),
        whatYouCanDo = listOf(
            BilingualText("RC ডাউনলোড ও তথ্য যাচাই", "RC status & details check"),
            BilingualText("মালিকানা পরিবর্তন (Transfer of Ownership)", "Transfer of vehicle ownership"),
            BilingualText("ডুপ্লিকেট RC ও ঠিকানা পরিবর্তন", "Duplicate RC & address update"),
            BilingualText("রোড ট্যাক্স, ফিটনেস ও NOC আবেদন", "Road tax, fitness & NOC")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("Vahan Parivahan পোর্টাল", "Vahan Parivahan Portal"),
                url = "https://vahan.parivahan.gov.in",
                domain = "vahan.parivahan.gov.in",
                note = BilingualText("যানবাহন নিবন্ধন ও RC সংক্রান্ত সব সেবা", "All vehicle registration & RC services")
            )
        ),
        steps = listOf(
            BilingualText(
                "vahan.parivahan.gov.in এ গিয়ে 'Vehicle Related Services' নির্বাচন করুন।",
                "Open vahan.parivahan.gov.in and select 'Vehicle Related Services'."
            ),
            BilingualText(
                "আপনার রাজ্য, RTO অফিস এবং গাড়ির রেজিস্ট্রেশন নম্বর দিয়ে লগইন করুন।",
                "Choose your state, RTO office, and enter your vehicle registration number."
            ),
            BilingualText(
                "প্রয়োজনীয় সেবা (ডুপ্লিকেট RC, মালিকানা পরিবর্তন বা ট্যাক্স) বেছে নিয়ে OTP যাচাই করুন।",
                "Select the required service (Duplicate RC, Transfer, Tax) and verify via OTP."
            ),
            BilingualText(
                "ডকুমেন্ট আপলোড ও অনলাইন ফি পরিশোধ করে রসিদ ডাউনলোড করুন।",
                "Upload documents, pay the applicable fee online, and download the receipt."
            )
        ),
        requiredDocs = listOf(
            BilingualText("মূল RC ও চেসিস/ইঞ্জিন নম্বরের বিবরণ", "Original RC & chassis/engine details"),
            BilingualText("বৈধ ইনস্যুরেন্স ও PUC সার্টিফিকেট", "Valid insurance & PUC certificate"),
            BilingualText("মালিকের পরিচয় ও ঠিকানার প্রমাণ", "Owner identity & address proof")
        ),
        feeInfo = BilingualText(
            "সেবা ও রাজ্যের নিয়ম অনুযায়ী নির্ধারিত ফি",
            "As per state RTO & service category"
        ),
        processingTime = BilingualText("অনলাইন রসিদ তাৎক্ষণিক · RC ৭–২১ দিন", "Instant receipt · RC 7–21 days"),
        tips = listOf(
            BilingualText(
                "পুরনো গাড়ি কেনা বা বেচার পর দ্রুত মালিকানা পরিবর্তন সম্পন্ন করুন।",
                "Always complete ownership transfer promptly after buying or selling a vehicle."
            )
        )
    ),
    DocumentGuide(
        id = "ayushman",
        category = DocCategory.HEALTH,
        iconKey = "ayushman",
        title = BilingualText("আয়ুষ্মান ভারত কার্ড (PM-JAY)", "Ayushman Bharat Card (PM-JAY)"),
        shortTitle = BilingualText("আয়ুষ্মান কার্ড", "Ayushman Card"),
        authority = BilingualText("National Health Authority", "National Health Authority"),
        summary = BilingualText(
            "যোগ্য পরিবারের জন্য আয়ুষ্মান ভারত স্বাস্থ্য কার্ডের যোগ্যতা যাচাই, e-KYC ও ডাউনলোড।",
            "Check eligibility, complete e-KYC, and download Ayushman Bharat PM-JAY health card."
        ),
        whatYouCanDo = listOf(
            BilingualText("তালিকায় নাম ও যোগ্যতা যাচাই", "Check beneficiary eligibility"),
            BilingualText("আধার OTP দিয়ে e-KYC সম্পন্ন", "Complete e-KYC with Aadhaar OTP"),
            BilingualText("আয়ুষ্মান কার্ড PDF ডাউনলোড", "Download Ayushman card PDF"),
            BilingualText("নতুন পরিবারের সদস্য যোগ করা", "Add eligible family member")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("NHA Beneficiary পোর্টাল", "NHA Beneficiary Portal"),
                url = "https://beneficiary.nha.gov.in",
                domain = "beneficiary.nha.gov.in",
                note = BilingualText("যোগ্যতা যাচাই, e-KYC ও কার্ড ডাউনলোড", "Eligibility check, e-KYC & download")
            )
        ),
        steps = listOf(
            BilingualText(
                "beneficiary.nha.gov.in পোর্টালে 'Beneficiary' সিলেক্ট করে মোবাইল নম্বর ও OTP দিয়ে লগইন করুন।",
                "Go to beneficiary.nha.gov.in, pick 'Beneficiary', and login via mobile OTP."
            ),
            BilingualText(
                "রাজ্য, স্কিম (PMJAY), জেলা ও আধার/রেশন কার্ড নম্বর দিয়ে নিজের পরিবারের নাম খুঁজুন।",
                "Search your family using state, scheme (PMJAY), district, and Aadhaar or ration ID."
            ),
            BilingualText(
                "নাম তালিকায় থাকলে পাশে থাকা 'e-KYC' বোতামে ক্লিক করে আধার OTP যাচাই ও ছবি দিন।",
                "If listed, click 'e-KYC', authenticate using Aadhaar OTP, and capture a live photo."
            ),
            BilingualText(
                "অনুমোদন হলে একই পোর্টাল থেকে আয়ুষ্মান কার্ড ডাউনলোড করুন।",
                "Once approved, download your Ayushman card directly from the same portal."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার কার্ড (মোবাইল নম্বর লিংকসহ)", "Aadhaar Card (linked with mobile)"),
            BilingualText("রেশন কার্ড / পারিবারিক পরিচয়পত্র", "Ration Card / Family ID"),
            BilingualText("সক্রিয় মোবাইল নম্বর", "Active mobile number")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("e-KYC অনুমোদন সাপেক্ষে কয়েক ঘণ্টা থেকে কয়েক দিন", "Hours to a few days after approval"),
        tips = listOf(
            BilingualText(
                "অনুমোদন না হলে নিকটবর্তী সরকারি হাসপাতাল বা CSC কেন্দ্রে গিয়ে সহায়তা নিন।",
                "Visit your nearest empanelled hospital or CSC center if you need help with e-KYC."
            )
        ),
        helpline = "14555"
    ),
    DocumentGuide(
        id = "abha",
        category = DocCategory.HEALTH,
        iconKey = "abha",
        title = BilingualText("ABHA হেলথ আইডি কার্ড", "ABHA Health ID Card"),
        shortTitle = BilingualText("ABHA কার্ড", "ABHA Card"),
        authority = BilingualText("Ayushman Bharat Digital Mission", "NHA / ABDM"),
        summary = BilingualText(
            "ডিজিটাল হেলথ রেকর্ড সংরক্ষণের জন্য ১৪ সংখ্যার ABHA নম্বর ও হেলথ কার্ড তৈরি।",
            "Create your 14-digit ABHA number to securely organize digital health records and prescriptions."
        ),
        whatYouCanDo = listOf(
            BilingualText("নতুন ABHA নম্বর তৈরি", "Create new ABHA number"),
            BilingualText("ABHA কার্ড ডাউনলোড ও প্রিন্ট", "Download & print ABHA card"),
            BilingualText("নিজের ABHA ঠিকানা (Health Address) তৈরি", "Set up custom ABHA address")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("ABHA অফিসিয়াল পোর্টাল", "ABHA Official Portal"),
                url = "https://abha.abdm.gov.in",
                domain = "abha.abdm.gov.in",
                note = BilingualText("সরাসরি ABHA তৈরি ও লগইন", "Create ABHA number & login")
            ),
            PortalLink(
                label = BilingualText("ABDM তথ্য পোর্টাল", "ABDM Info Portal"),
                url = "https://abdm.gov.in",
                domain = "abdm.gov.in",
                note = BilingualText("ডিজিটাল স্বাস্থ্য মিশনের তথ্য", "Digital health mission details")
            )
        ),
        steps = listOf(
            BilingualText(
                "abha.abdm.gov.in পোর্টালে 'Create ABHA Number' অপশনে ক্লিক করুন।",
                "Click 'Create ABHA Number' on abha.abdm.gov.in."
            ),
            BilingualText(
                "আধার কার্ড বা ড্রাইভিং লাইসেন্সের মাধ্যমে পরিচয় যাচাই করুন।",
                "Verify your identity using Aadhaar OTP or Driving License."
            ),
            BilingualText(
                "পছন্দমতো একটি ABHA Address তৈরি করে কার্ড ডাউনলোড করুন।",
                "Choose a preferred ABHA address and download your digital card."
            )
        ),
        requiredDocs = listOf(
            BilingualText("আধার কার্ড অথবা ড্রাইভিং লাইসেন্স", "Aadhaar Card or Driving License"),
            BilingualText("OTP পাওয়ার জন্য মোবাইল নম্বর", "Mobile number for OTP")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("তাৎক্ষণিক (কয়েক মিনিটেই)", "Instant (a few minutes)"),
        tips = listOf(
            BilingualText(
                "এটি স্বেচ্ছামূলক ডিজিটাল স্বাস্থ্য আইডি—এতে আপনার মেডিকেল রিপোর্ট এক জায়গায় রাখা যায়।",
                "ABHA is voluntary and lets you link medical reports from participating hospitals."
            )
        )
    ),
    DocumentGuide(
        id = "ration",
        category = DocCategory.HEALTH,
        iconKey = "ration",
        title = BilingualText("রেশন কার্ড ও NFSA পোর্টাল", "Ration Card & NFSA Portal"),
        shortTitle = BilingualText("রেশন কার্ড", "Ration Card"),
        authority = BilingualText("খাদ্য ও গণবণ্টন বিভাগ (NFSA)", "Dept. of Food & Public Distribution"),
        summary = BilingualText(
            "সকল রাজ্যের অফিসিয়াল রেশন কার্ড পোর্টাল লিংক, নতুন আবেদন, সদস্য সংযোজন ও ই-রেশন যাচাই।",
            "Directory of state-wise ration card portals, new applications, member additions & status."
        ),
        whatYouCanDo = listOf(
            BilingualText("নিজের রাজ্যের অফিসিয়াল খাদ্য পোর্টাল খোঁজা", "Find your state's official food portal"),
            BilingualText("নতুন রেশন কার্ড ও সদস্য যোগের নির্দেশিকা", "New card & add-member guidance"),
            BilingualText("রেশন কার্ডে আধার লিংক স্ট্যাটাস দেখা", "Check Aadhaar seeding status"),
            BilingualText("One Nation One Ration তথ্য", "One Nation One Ration Card info")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("NFSA জাতীয় পোর্টাল", "NFSA National Portal"),
                url = "https://nfsa.gov.in",
                domain = "nfsa.gov.in",
                note = BilingualText("সব রাজ্যের রেশন পোর্টালের অফিসিয়াল তালিকা", "State-wise ration card portal directory")
            )
        ),
        steps = listOf(
            BilingualText(
                "nfsa.gov.in ওয়েবসাইটে গিয়ে 'Ration Cards' → 'Ration Card Details on State Portals' ক্লিক করুন।",
                "Visit nfsa.gov.in and open 'Ration Cards' → 'Ration Card Details on State Portals'."
            ),
            BilingualText(
                "তালিকা থেকে আপনার রাজ্য বেছে নিলে সরাসরি রাজ্যের অফিসিয়াল খাদ্য দপ্তরের পোর্টাল খুলে যাবে।",
                "Pick your state to open your official State Food & Civil Supplies portal."
            ),
            BilingualText(
                "রাজ্যের পোর্টালে মোবাইল নম্বর দিয়ে লগইন করে নতুন কার্ড, সংশোধন বা ই-রেশন ডাউনলোডের ফর্ম পূরণ করুন।",
                "Log in on the state portal to apply for a new card, update details, or download e-Ration."
            ),
            BilingualText(
                "পরিবারের সবার আধার কার্ডের কপি ও ঠিকানার প্রমাণ আপলোড করে অ্যাপ্লিকেশন নম্বর সংরক্ষণ করুন।",
                "Upload family Aadhaar copies and address proof, and save your acknowledgement number."
            )
        ),
        requiredDocs = listOf(
            BilingualText("পরিবারের সব সদস্যের আধার কার্ড", "Aadhaar Cards of all family members"),
            BilingualText("ঠিকানার প্রমাণ (বিদ্যুৎ বিল / ভাড়ার চুক্তি / ভোটার কার্ড)", "Address proof (Utility Bill / Voter ID)"),
            BilingualText("আয়ের প্রমাণপত্র ও পাসপোর্ট ছবি (প্রযোজ্য ক্ষেত্রে)", "Income proof & photo (as required by state)")
        ),
        feeInfo = BilingualText("বিনামূল্যে / রাজ্যের নিয়ম অনুযায়ী ন্যূনতম ফি", "Free / minimal fee per state rules"),
        processingTime = BilingualText("রাজ্যভেদে ১৫–৪৫ দিন", "15–45 days depending on state"),
        tips = listOf(
            BilingualText(
                "রেশন কার্ড সংক্রান্ত নিয়ম রাজ্যভেদে ভিন্ন হয়, তাই সর্বদা নিজের রাজ্যের অফিসিয়াল পোর্টাল ব্যবহার করুন।",
                "Ration card forms vary by state—always complete applications on your official state portal."
            )
        )
    ),
    DocumentGuide(
        id = "udid",
        category = DocCategory.HEALTH,
        iconKey = "udid",
        title = BilingualText("UDID প্রতিবন্ধী কার্ড (Swavlamban)", "UDID Disability Card (Swavlamban)"),
        shortTitle = BilingualText("UDID কার্ড", "UDID Card"),
        authority = BilingualText("সামাজিক ন্যায় ও ক্ষমতায়ন মন্ত্রক", "DEPwD, Govt of India"),
        summary = BilingualText(
            "বিশেষভাবে সক্ষম ব্যক্তিদের জন্য ইউনিক ডিসেবিলিটি আইডি (UDID) কার্ড আবেদন ও ডাউনলোড।",
            "Apply for, renew, track, and download the Unique Disability ID (Swavlamban) card."
        ),
        whatYouCanDo = listOf(
            BilingualText("নতুন প্রতিবন্ধী শংসাপত্র ও UDID আবেদন", "Apply for Disability Cert & UDID"),
            BilingualText("আবেদনের স্ট্যাটাস ট্র্যাক", "Track application status"),
            BilingualText("ই-UDID কার্ড ডাউনলোড", "Download e-UDID card")
        ),
        portalLinks = listOf(
            PortalLink(
                label = BilingualText("Swavlamban Card পোর্টাল", "Swavlamban Card Portal"),
                url = "https://www.swavlambancard.gov.in",
                domain = "swavlambancard.gov.in",
                note = BilingualText("অফিসিয়াল UDID আবেদন ও ডাউনলোড", "Official UDID registration & download")
            )
        ),
        steps = listOf(
            BilingualText(
                "swavlambancard.gov.in পোর্টালে 'Apply for Disability Certificate & UDID Card' নির্বাচন করুন।",
                "Click 'Apply for Disability Certificate & UDID Card' on swavlambancard.gov.in."
            ),
            BilingualText(
                "ব্যক্তিগত, ঠিকানা, কর্মসংস্থান ও প্রতিবন্ধকতা সংক্রান্ত তথ্য নির্ভুলভাবে পূরণ করুন।",
                "Fill in personal, address, employment, and disability details accurately."
            ),
            BilingualText(
                "আগের প্রতিবন্ধী শংসাপত্র (থাকলে), ছবি, স্বাক্ষর ও পরিচয়পত্র আপলোড করে সাবমিট করুন।",
                "Upload existing certificate (if any), photo, signature, and ID proof, then submit."
            ),
            BilingualText(
                "জেলা মেডিকেল বোর্ডের যাচাই সম্পন্ন হলে পোর্টাল থেকে ই-UDID ডাউনলোড করতে পারবেন।",
                "After medical authority verification, download your e-UDID from the portal."
            )
        ),
        requiredDocs = listOf(
            BilingualText("রঙিন ছবি ও স্বাক্ষর/টিপসই", "Color photo & signature/thumbprint"),
            BilingualText("পরিচয় ও ঠিকানার প্রমাণ (আধার / ভোটার)", "Identity & address proof (Aadhaar / Voter ID)"),
            BilingualText("আগের প্রতিবন্ধী শংসাপত্র (যদি থাকে)", "Previous disability certificate (if available)")
        ),
        feeInfo = BilingualText("সম্পূর্ণ বিনামূল্যে", "Completely Free"),
        processingTime = BilingualText("মেডিকেল বোর্ড যাচাইয়ের পর সাধারণত ২–৬ সপ্তাহ", "Usually 2–6 weeks after assessment"),
        tips = listOf(
            BilingualText(
                "UDID কার্ড সারা দেশে সরকারি সুবিধা ও ছাড়ের জন্য একক পরিচয়পত্র হিসেবে কাজ করে।",
                "The UDID card serves as a single valid disability ID across India."
            )
        )
    )
)
