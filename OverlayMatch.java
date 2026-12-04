final class OverlayMatch {
    private static boolean isTcgOverlay(Object listener) {
        for (Class<?> type = listener == null ? null : listener.getClass();
             type != null; type = type.getSuperclass()) {
            if ("com.pixelmonmod.tcg.gui.GuiTCGOverlay".equals(type.getName())) {
                return true;
            }
        }
        return false;
    }
}
