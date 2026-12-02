package moneynote.service;

/**
 * 한 분류가 차지하는 지출 금액과 비중. (F7)
 *
 * @param categoryId   분류 id, 기타로 묶은 줄이면 -1
 * @param categoryName 분류 이름
 * @param amount       지출 합계(원)
 * @param percent      그 달 전체 지출에서 차지하는 비중(%)
 */
public record CategoryShare(int categoryId, String categoryName, long amount, double percent) {
}
