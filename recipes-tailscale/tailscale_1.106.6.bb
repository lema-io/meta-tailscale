require tailscale.inc

# Find checksum with: https://pkgs.tailscale.com/stable/tailscale_${PV}_${ARCH_DIR}.tgz.sha256
SRC_URI[386.sha256sum]       = "5d720941e1c418a5514bb1a135171de4abb7816c56ef4b36daa6cc74853e3b54"
SRC_URI[amd64.sha256sum]     = "c5913f5e0ffe507759df6bdc318c6668b808dd798dd48ccdb085403c3b702eb7"
SRC_URI[arm.sha256sum]       = "ea9d0c86cc5018233ad4a0669e0ddda5de9b38c97d86782ff59cbfee04d620fc"
SRC_URI[arm64.sha256sum]     = "76acc25127c51ea02241030e996e986144d8b9e1097140bba84bd37853ed0c28"
