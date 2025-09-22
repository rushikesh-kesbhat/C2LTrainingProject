package com.c2lbiz.operations;

import java.util.Calendar;
import java.util.Date;
import org.joda.time.Months;
import org.joda.time.Years;
import java.util.Iterator;
//import com.c2lbiz.symbiosys.systemcommon.dataobjects.masters.ProcessDateDO;
import java.util.List;
//import org.apache.commons.lang3.StringUtils;
import org.joda.time.ReadablePartial;
import org.joda.time.Days;
import org.joda.time.LocalDate;
import java.util.GregorianCalendar;
//import org.apache.commons.validator.GenericValidator;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.sql.Timestamp;
import java.util.Calendar;

@SuppressWarnings("unused")
public class DateUtil {
	public static int getAge(final Date dob, final Date referenceDt,
			final int monthsFromReferenceDt) {
		return getAge(dob, "NEARESTBIRTHDAY",
				forwardDateByMonths(referenceDt, monthsFromReferenceDt));
	}

	public static int getAge(final Date dob, final Date referenceDt) {
		return getAge(dob, "LASTBIRTHDAY", referenceDt);
	}

	public static int getAge(final Date dob, final String ageCalculationBasis,
			final Date referenceDt) {
		final Years years = Years.yearsBetween((ReadablePartial) new LocalDate(
				(Object) dob), (ReadablePartial) new LocalDate(
				(Object) referenceDt));
		if (ageCalculationBasis.equals("LASTBIRTHDAY")) {
			return years.getYears();
		}
		if (ageCalculationBasis.equals("NEXTBIRTHDAY")) {
			if (new LocalDate((Object) dob).getDayOfMonth() == new LocalDate(
					(Object) referenceDt).getDayOfMonth()
					&& new LocalDate((Object) dob).getMonthOfYear() == new LocalDate(
							(Object) referenceDt).getMonthOfYear()) {
				return years.getYears();
			}
			return years.getYears() + 1;
		} else {
			final Months months = Months.monthsBetween(
					(ReadablePartial) new LocalDate((Object) dob),
					(ReadablePartial) new LocalDate((Object) referenceDt));
			if (months.getMonths() % 12 < 6) {
				return years.getYears();
			}
			return years.getYears() + 1;
		}
	}

	public static Date forwardDateByMonths(Date dateToForward, final int months) {
		final Calendar c = Calendar.getInstance();
		c.setTime(dateToForward);
		c.add(2, months);
		dateToForward = c.getTime();
		return dateToForward;
	}
	
	 public static Date getFormattedDate(final String dtStr, final String format) {
	        Date dtUtil = null;
	        if (dtStr != null && dtStr.trim().length() > 0) {
	            final SimpleDateFormat df = new SimpleDateFormat(format);
	            try {
	                dtUtil = df.parse(dtStr);
	            }
	            catch (Exception ex) {
	                ex.printStackTrace();
	            }
	        }
	        return dtUtil;
	    }

}