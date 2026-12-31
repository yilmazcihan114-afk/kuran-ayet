#!/bin/bash
# Sanal telefonda her ekranı açıp görüntüsünü alır.
P=com.yilmazcihan.kuranayet
mkdir -p ekranlar
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb root; adb wait-for-device; sleep 5
adb shell settings put global window_animation_scale 0
adb shell pm grant $P android.permission.POST_NOTIFICATIONS
adb logcat -c
cek() { sleep "${2:-5}"; adb exec-out screencap -p > "ekranlar/$1.png"; }
ac() { adb shell am force-stop $P; adb shell am start -W -n "$P/.$1" $3 >/dev/null; cek "$2" "${4:-5}"; }
adb shell am start -W -n $P/.MainActivity; cek 01-ana 120
adb shell input swipe 540 1900 540 500 300; cek 02-ana-alt
ac SureListesi 03-sureler
ac SureActivity 04-sure "--ei sure 1"
ac Vakitler 05-vakitler
ac Kible 06-kible
ac Imsakiye 07-imsakiye
ac OnemliGunler 08-gunler
ac Mesajlar 09-mesajlar "--ei no 3"
ac DiniBilgiler 10-bilgiler
ac DuvarKagidi 11-duvar "" 40
for i in 0 1 2 3 4; do ac Onizleme "12-foto$i" "--ei no $((8+i))" 40; done
ac Ayarlar 13-ayarlar
ac KissaActivity 14-kissa "--ei no 0"
ac Hakkinda 15-hakkinda
# Bildirim: alıcıyı doğrudan tetikle
adb shell input keyevent KEYCODE_HOME
adb shell am broadcast -n $P/.AlarmAlici -a vakit --ei vakit 4
adb shell cmd statusbar expand-notifications; cek 16-bildirim
adb logcat -d -s AndroidRuntime:E DuvarKagidi:W > ekranlar/hatalar.txt
