SUMMARY = "Initramfs Aos RPi first-boot user setup from firstrun.sh"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "file://aos-firstrun-user.sh"
S = "${UNPACKDIR}"

do_install() {
    install -d ${D}/init.d
    install -m 0755 ${UNPACKDIR}/aos-firstrun-user.sh ${D}/init.d/aos-firstrun-user.sh
}

FILES:${PN} = "/init.d/aos-firstrun-user.sh"
RDEPENDS:${PN} = "initramfs-framework-base"