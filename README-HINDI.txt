ADV SIM MSG PROFESSIONAL UPDATE - V17 / V26
============================================

IS UPDATE ME KYA FIX HUA
- SIM selection ab Android ke actual SIM SLOT (SIM 1 / SIM 2) se map hota hai; active SIM list ke order par depend nahi karta.
- SIM 1 aur SIM 2 ki daily limit alag-alag save hoti hai. Ek limit badalne se doosri limit overwrite nahi hoti.
- Dono SIM mode sirf maujood/active SIM slots ko use karta hai.
- Settings Save par real save result check hota hai; invalid limit/delay par error aata hai.
- SMS report ab Android ke SMS-sent callback ka wait karti hai. Operator/network failure ko Safal nahi bataya jayega. Ye delivery receipt nahi hai; sirf handset/operator send confirmation hai.
- Queue, report, limits aur delay local app data me save hote hain. Restart ke baad pending queue app dobara kholne par resume ho sakti hai.
- Customer app me consent checkbox ab pehle se checked nahi hota.
- Contacts/SMS queue ka Android cloud backup band kiya gaya hai.
- Admin HTML me customer fields escape kiye gaye hain; date expiry local timezone se banti hai.
- GitHub token ab Admin APK ke andar build nahi hota. Admin app kholte waqt PIN aur GitHub token manually daalna hota hai. Token app session ke JavaScript memory me rahta hai, localStorage me save nahi hota; app band karne par phir daalna hoga.

GITHUB SETUP
1. Dono ZIP alag-alag extract karein. Dono repo ke root me app/, .github/, build.gradle, settings.gradle dikhne chahiye.
2. GitHub par do repositories rakhein:
   - Customer repo: ADV-SIM-MSG
   - Admin repo: ADV-SIM-MSG-ADMIN
3. GitHub Gist me licence.json file banayein. Starting content:
   {"customers": []}
   Gist ID copy karein.
4. Customer repository -> Settings -> Secrets and variables -> Actions -> New repository secret:
   Name: GIST_ID
   Value: aapki Gist ID
5. Admin repository me bhi ek secret banayein:
   Name: GIST_ID
   Value: wahi Gist ID
   ADMIN_TOKEN secret ab build ke liye zaroori nahi hai.
6. ZIP ke andar ka content repository ke root me upload karein (outer folder ke andar nested na ho).
7. Actions -> Build APK -> Run workflow. Successful run ke Artifacts se APK download karein.
8. Admin app kholte waqt PIN 1234 (abhi default) aur GitHub Personal Access Token daalein. Token me sirf gist access permission honi chahiye. Token kisi ko share na karein.
9. Customer app ko internet aur SMS/Phone permissions allow karein. SIM list dekhne ke liye Phone permission zaroori hai; contact import ke liye Contacts permission allow karein.

CUSTOMER APP TEST CHECKLIST
- Pehle ek test number aur chhota message use karein; recipients ki permission/consent ke bina promotional SMS na bhejein.
- Settings me SIM 1 limit 25, SIM 2 limit 0 set karke save karein; app band karke kholkar verify karein ki values 25 / 0 hi hain.
- Phir SIM 1 choose karke test karein. SIM 2 ke liye ulta test karein.
- Dual SIM phone me SIM slot labels aur operator selection phone ke SIM settings se verify karein.
- Ek SMS ke baad Report me Safal/Fail status dekhein. Status 'sent to operator' hai, recipient delivery guarantee nahi.
- Battery saver/background restrictions kuch phones par queue ko rok sakte hain. Pending queue resume ke liye app dobara kholna pad sakta hai.

IMPORTANT SECURITY / RELEASE LIMITS
- GitHub Gist PUBLIC hai. Isliye licence.json me customer names, phone numbers, payment details ya koi personal/sensitive data na rakhein. Is current design me customer record Gist se public-read hota hai. Commercial release se pehle private authenticated backend/API banana zaroori hai.
- Admin PIN 1234 sirf basic local screen lock hai, strong server authentication nahi. Release se pehle Config.java me PIN badlein; APK reverse engineering se local PIN recover ho sakta hai.
- ZIP me purana adv.keystore aur build.gradle signing password maujood hai. Is signing key ko secure commercial release ke liye compromised samjhein. Naya private keystore banakar GitHub Secrets se signing configure karein; keystore/password ko public repository me upload na karein. Existing signed app ko update karne ke liye signing key badalne par app update install nahi hoga; migration plan chahiye.
- SMS send permission aur bulk messaging par Google Play / carrier / TRAI rules lagu hote hain. Sirf opted-in recipients ko message bhejein, sender identity aur opt-out process rakhein, aur local telecom rules follow karein.
- Ye ZIP source-level fixes ke saath diya ja raha hai; actual devices, operators, Android versions aur GitHub Actions par APK build/run test is session me nahi hua. Release se pehle real dual-SIM testing zaroor karein.

TROUBLESHOOTING
- Gist ID missing: respective repo ke Actions Secret me GIST_ID check karein, phir APK rebuild karein.
- Admin save 401: GitHub token invalid/expired ho sakta hai.
- Admin save 403: token me gist permission check karein.
- Admin save 404: Gist ID verify karein.
- SIM not active: Android Settings me SIM enabled hai aur app ko Phone permission mili hai ya nahi check karein.
- SMS fail: SMS pack/balance, network, default SMS capability, SIM status aur carrier restrictions check karein.
- Daily limit 0: us SIM se campaign nahi chalega; Settings me valid limit set karein.
