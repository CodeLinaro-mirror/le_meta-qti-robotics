DEPENDS += '${@bb.utils.contains("WITHIN_EXT_SDK", "1", "qim-sysroot", "", d)}'
