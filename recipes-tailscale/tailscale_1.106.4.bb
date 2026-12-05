require tailscale.inc

# Find checksum with: https://pkgs.tailscale.com/stable/tailscale_${PV}_${ARCH_DIR}.tgz.sha256
SRC_URI[386.sha256sum]       = "a5612b1f3410aab525192a1a9aad4938103f1233151ca76b24a3bf2a90e660d5"
SRC_URI[amd64.sha256sum]     = "b2ed0c7b6109669d690ceef57e9112a0fc24f45c5cafacdc2ae999a91d1050f1"
SRC_URI[arm.sha256sum]       = "6ecc5b5f00c904fb2d43c4cde328093e7fce112f3b4a844012d455dc4671550a"
SRC_URI[arm64.sha256sum]     = "60f9338104b1fef6cb1a9bfc2343ada46af245f31ec725851df267b8fa4d987d"
