require tailscale.inc

# Find checksum with: https://pkgs.tailscale.com/stable/tailscale_${PV}_${ARCH_DIR}.tgz.sha256
SRC_URI[386.sha256sum]       = "0dacbd54d72262a81bf6d153d737e717ef6fb42c0ab64df66b68aa4e26cfabbd"
SRC_URI[amd64.sha256sum]     = "260dac5f494b7cac5f15afcf52231295e225d7d4200d3cee5af8ba53bc6ccf60"
SRC_URI[arm.sha256sum]       = "2514d7551d3d0af18f300933447f216b648a4467b33863311785bccf458353d2"
SRC_URI[arm64.sha256sum]     = "1b73d75f98f3cbc86783b6a8354e1c1935946b025703311cf3dee2ba473b0c14"
