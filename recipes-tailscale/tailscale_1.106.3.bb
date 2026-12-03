require tailscale.inc

# Find checksum with: https://pkgs.tailscale.com/stable/tailscale_${PV}_${ARCH_DIR}.tgz.sha256
SRC_URI[386.sha256sum]       = "632f0be4159f27b2cbde49aa22e547e0851a3eff818800672649c4ccb6607a6f"
SRC_URI[amd64.sha256sum]     = "ac5448a454988d2463aca4676ba90a930d4c810169c1fd691c20c046692435e2"
SRC_URI[arm.sha256sum]       = "43d086c1fd2d461bc6eae515e2adb5de0e3bc1d4d5d6a5b8cdc3b126e1aa158c"
SRC_URI[arm64.sha256sum]     = "d02e91069fcb8cb6031cfc00d406db240905adc2f89d5937bd6a5d402ef4f2cb"
