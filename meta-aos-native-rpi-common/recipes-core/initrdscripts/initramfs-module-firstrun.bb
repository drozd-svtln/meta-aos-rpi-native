SUMMARY = "Initramfs Aos RPi first-boot user setup from firstrun.sh"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "file://97-firstrun"
S = "${UNPACKDIR}"

do_install() {
    install -d ${D}/init.d
    install -m 0755 ${UNPACKDIR}/97-firstrun ${D}/init.d/97-firstrun
}

FILES:${PN} = "/init.d/97-firstrun"
RDEPENDS:${PN} = "initramfs-framework-base"
