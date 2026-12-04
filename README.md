# Hindi Doc Maker v2 (Android)

One tap: **topic → finished Hindi documentary video**, using real AI tools for each job:

| Job | Tool |
|---|---|
| Script, title, description, tags | Google Gemini |
| Pictures (first frame of every shot) | Google Gemini image ("Nano Banana") |
| Hindi voiceover + exact subtitles | ElevenLabs (or Gemini voice) |
| Video clips (picture → moving shot) | Gemini Omni Flash (Flow's model) · xAI Grok Imagine · Kling AI |
| Final edit (clips + voice + subtitles + title + music) | Done on the phone |

Everything you pay for (voices, pictures, clips) is saved on the phone, so closing the app never loses paid work.

## Keys you need
- **Gemini** – aistudio.google.com/apikey → turn on billing (pictures and Omni video are not on the free tier).
- **ElevenLabs** – elevenlabs.io → Developers → API keys. Add a Hindi voice from the Voice Library, then tap "Load my voices" in the app.
- **Grok** (optional) – console.x.ai · **Kling** (optional) – app.klingai.com/global/dev

## Rough cost for a 3-minute video (20 clips)
- Omni Flash 720p ≈ $20 · 360p ≈ $7
- Grok 720p ≈ $14 · 480p ≈ $10
- Kling std ≈ $17–25
- Pictures ≈ $1.20 · Voice: ~2,700 characters from your ElevenLabs plan
- Cheaper: Settings → "AI video for" → every 2nd scene / first 3 scenes; the other scenes use pictures with camera motion.

The app shows a live estimate before you start.

## 🎨 Copy a video's style (new in v6.13)
In **📊 Analyze a video**, paste a YouTube link or pick a video file from the phone, then tap **🎨 Learn this video's style**.
Gemini watches the first 10 minutes and learns the picture style, how often pictures change, the story structure, hook and narration.
Tap **✅ Use this style**: the picture style, "pictures change every" timing, pacing, transitions and subtitles are set for you, and every new script follows the same structure — with your own original story and words.

## Build
Every push to `main` builds the APK in GitHub Actions → download **HindiDocMaker-apk**.

## ☁️ Cloud video bot (new in v5.3)
Let GitHub make the AI clips while your phone is locked. The bot lives in a separate repo, **doc-video-bot** (see its README for the 10-minute setup).
Then in the app: ⚙️ Settings → ☁️ Cloud video bot → GitHub token + repo → tap **☁️ Send to cloud bot**, later **⬇️ Get clips**.
**🆓 v5.4:** pick "My own model — Kaggle free GPU" as the bot engine to make clips at ₹0 with open-source LTX-Video or Wan 2.2.

## 📺 Channel styles (new in v6.16)
Step 1 now has a **Channel style** gallery — one tap sets the picture theme, colour look, text pack, transitions, camera motion, subtitles and effects together. 16 looks inspired by famous picture-only channels:
Dark minimal (LEMMiNO-style) · Tech blue (ColdFusion) · Paper collage (Vox / Johnny Harris) · War map atlas (Epic History / Kings and Generals) · Doodle sketch (History Matters) · Cartoon cutout (OverSimplified) · Eerie CGI mystery (Bedtime Stories) · Red-black mystery (Zem TV) · Divine mythology (Project Shivoham) · Indian miniature · Retro Bollywood poster · Cosmic flat science (Kurzgesagt-inspired) · Noir crime file · Dark infographic (Dhruv Rathee-style) · VHS found footage · Real-life story (SR PAY).
Only the *look* is borrowed — channel names never go into picture prompts, and your story, words and pictures stay original.
Also new: 7 colour looks (cold blue, crimson, sepia, retro 70s, VHS, divine gold, pastel) and a **🧻 Texture overlay** (paper, halftone, VHS scanlines, film dust, dreamy glow).

## 🔥 High-impact intros (new in v6.17)
- 6 new title animations with bundled premium fonts (Anton, Bebas Neue, Cinzel, Bungee, Archivo Black — work offline): **Thumbnail slam**, **Epic trailer gold**, **Picture inside giant letters**, **Split slash**, **3D pop + sun rays**, **Kinetic word stack**. The longest word becomes the highlighted "hero" word.
- Text packs and channel styles now pick these automatically (Title animation = Auto).
- **🔥 Scroll-stopping intro pictures** — the first 2 scenes get thumbnail-level prompts (bold close-up subject, rim light, high contrast).
- **💥 Opening hit** — white flash + punch-in zoom on the first frame.
