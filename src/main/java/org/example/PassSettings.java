package com.example;
/**
 * Набор параметров для генерации пароля
 * Объект создаётся перед каждой генерацией и не изменяется после создания
 * Используется классами {@link Main} и {@link PassGen}
 */
public class PassSettings {
    private final int len;
    private final boolean ru;
    private final boolean eng;
    private final boolean up;
    private final boolean low;
    private final boolean spec;
    private final boolean dig;
    private final boolean reqdig;
    private final String reqdigstr;
    /**
     * Создаёт набор параметров генерации
     * @param len       длина пароля
     * @param ru        использовать русские буквы
     * @param eng       использовать английские буквы
     * @param up        использовать заглавные буквы
     * @param low       использовать строчные буквы
     * @param spec      использовать спецсимволы
     * @param dig       использовать цифры
     * @param reqdig    требуются обязательные цифры
     * @param reqdigstr строка с обязательными цифрами
     */
    public PassSettings(int len, boolean ru, boolean eng, boolean up, boolean low, boolean spec, boolean dig, boolean reqdig, String reqdigstr) {
        this.len = len;
        this.ru = ru;
        this.eng = eng;
        this.up = up;
        this.low = low;
        this.spec = spec;
        this.dig = dig;
        this.reqdig = reqdig;
        this.reqdigstr = reqdigstr;
    }
    /**
     * Формирует строку параметров для записи в лог
     * @return строка с настройками генерации
     */
    public String toLogString() {
        return String.format(
                "длина=%d, рус=%b, англ=%b, заглавные=%b, строчные=%b, спец=%b, цифры=%b, обяз.цифры=%b, цифры.список='%s'",
                len, ru, eng, up, low, spec, dig, reqdig, reqdigstr == null ? "" : reqdigstr
        );
    }
    /**
     * Возвращает длину пароля
     * @return длина пароля
     */
    public int getlen() { return len; }
    /**
     * Проверяет, используются ли русские буквы
     * @return true, если русские буквы включены
     */
    public boolean isru() { return ru; }
    /**
     * Проверяет, используются ли английские буквы
     * @return true, если английские буквы включены
     */
    public boolean iseng() { return eng; }
    /**
     * Проверяет, используются ли заглавные буквы
     * @return true, если заглавные буквы включены
     */
    public boolean isup() { return up; }
    /**
     * Проверяет, используются ли строчные буквы
     * @return true, если строчные буквы включены
     */
    public boolean islow() { return low; }
    /**
     * Проверяет, используются ли спецсимволы
     * @return true, если спецсимволы включены
     */
    public boolean isspec() { return spec; }
    /**
     * Проверяет, используются ли цифры
     * @return true, если цифры включены
     */
    public boolean isdig() { return dig; }
    /**
     * Проверяет, требуются ли обязательные цифры
     * @return true, если обязательные цифры включены
     */
    public boolean isreqdig() { return reqdig; }
    /**
     * Возвращает строку с обязательными цифрами
     * @return строка обязательных цифр или null, если не задана
     */
    public String getreqdigstr() { return reqdigstr; }
}