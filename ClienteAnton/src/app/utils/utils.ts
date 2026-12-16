import { Period } from "../Stores/stats.store";

export class Utils {

  public static getDateRange(period: Period): { start: Date; end: Date } {
    let start = new Date();
    let end = new Date();

    switch (period) {
      case '24h':
        start.setDate(start.getDate() - 1);
        break;
      case '7d':
        start.setDate(start.getDate() - 7);
        break;
      case 'month':
        start.setMonth(start.getMonth() - 1);
        break;
    }

    return { start, end };
  }
}
 