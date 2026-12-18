package sn.ept.boutiques.web;

import java.math.BigDecimal;

public record ChiffreAffairesDto(Long boutiqueId, String boutique, BigDecimal total) {
}
