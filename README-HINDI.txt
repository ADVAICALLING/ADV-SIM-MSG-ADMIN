ADV SIM MSG - PURA PROCESS (Miss Call wala hi system, Pastebin bilkul nahi)

KAISE KAAM KARTA HAI
Admin App --likhta hai--> GitHub Register (licence.json) <--padhta hai-- Customer App
Token sirf Admin ke paas hai, isliye sirf Admin likh sakta hai. Customer sirf padhta hai.
Customer app har 20 second me register padhta hai. Device Code match + ACTIVE + date bachi hai to app chalta hai.
Ek Device Code = ek mobile. Dusre mobile me nahi chalega.

ONE TIME SETUP - SAB GITHUB PAR, APP ME KUCH NAHI DALNA
1. gist.github.com kholo. Filename: licence.json  Andar likho: {"customers":[]}
   Create public gist dabao. Address me jo lamba hissa hai wahi GIST ID hai, note kar lo.
2. Token banao: Photo -> Settings -> Developer settings -> Personal access tokens
   -> Tokens (classic) -> Generate new token. Expiration: No expiration.
   Sirf "gist" par tick karo. Generate. ghp_ wala token copy kar lo, kisi ko mat bhejna.
3. Do repo banao, dono Public: ADV-SIM-MSG aur ADV-SIM-MSG-ADMIN
4. Secret dalo:
   - Customer repo ADV-SIM-MSG me: Settings -> Secrets and variables -> Actions
     -> New repository secret. Name: GIST_ID   Secret: apni Gist ID
   - Admin repo ADV-SIM-MSG-ADMIN me do secret:
     Name: GIST_ID       Secret: wahi Gist ID
     Name: ADMIN_TOKEN   Secret: ghp_ wala token
   Token customer wale repo me bilkul mat dalo.
5. Code upload: ZIP extract karke saari file repo ke root par dalo.
   app, .github, build.gradle seedha dikhne chahiye, folder ke andar band nahi.
   .github folder upload na ho to Add file -> Create new file ->
   naam .github/workflows/build.yml likh kar ZIP wali build.yml ka text paste karo.
6. APK banao: Actions -> Build APK -> Run workflow. Hara tick aaye to
   build khol kar neeche Artifacts se APK download karo.
7. Install: Purana app delete karke naya install karo.
   "Install anyway" aaye to wahi dabao, Play Protect band mat karo.

ROZ KA KAAM
Customer app kholega, Device Code dikhega, WhatsApp se tumhe bhejega.
Admin app kholo, PIN 1234 hai. Naam, mobile, Device Code, validity
(1 Mahina / 2 Mahina / 1 Saal), price dal kar Activate dabao.
"Save ho gaya" aaye to ho gaya. Customer ka app 20 second me khul jayega.
Band karna ho to Deactivate. Date khatam par apne aap band.
Mobile badle to Device Reset karke naya code dalo.

GALTI HO TO
- "Gist ID nahi mili" = us repo ke Secret me GIST_ID nahi dala, ya dalne ke baad APK dobara nahi banaya
- "Token nahi mila" = Admin repo me ADMIN_TOKEN secret nahi hai
- Save nahi hua 401/404 = token galat hai ya gist par tick nahi kiya tha
- Deactivate ke baad bhi chal raha = customer ke mobile me internet chalu karke 20 second ruko
- Secret dalne ke baad hamesha naya APK banao, purane APK me secret nahi jata
