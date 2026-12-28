#!/usr/bin/env bash
set -e
: "${KEYSTORE_PASS:?Defina a variavel de ambiente KEYSTORE_PASS com a senha do release.keystore}"

# Requer: javac (JDK 11+), aapt, zipalign, apksigner, android-framework-res e r8.jar
# Para baixar o r8.jar (D8):
# curl -sSL -o r8.jar https://dl.google.com/dl/android/maven2/com/android/tools/r8/8.2.47/r8-8.2.47.jar

mkdir -p build/classes_stubs build/classes_app build/dex build/out

javac --release 8 -d build/classes_stubs $(find stubs -name '*.java')
javac --release 8 -cp build/classes_stubs -d build/classes_app $(find src -name '*.java')

java -cp r8.jar com.android.tools.r8.D8 \
  --min-api 24 \
  --output build/dex \
  $(find build/classes_app -name '*.class')

aapt package -f \
  -M AndroidManifest.xml \
  -S res \
  -I /usr/share/android-framework-res/framework-res.apk \
  -F build/out/unaligned.apk

(cd build/dex && aapt add ../out/unaligned.apk classes.dex)
zipalign -f -p 4 build/out/unaligned.apk build/out/aligned.apk

apksigner sign \
  --ks "${KEYSTORE:-release.keystore}" \
  --ks-key-alias "${KEY_ALIAS:-antigravity}" \
  --ks-pass pass:$KEYSTORE_PASS \
  --key-pass pass:$KEYSTORE_PASS \
  --out Antigravity.apk \
  build/out/aligned.apk

apksigner verify Antigravity.apk
echo "Build concluído: Antigravity.apk"
