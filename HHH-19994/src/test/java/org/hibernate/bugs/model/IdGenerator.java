package org.hibernate.bugs.model;

import java.util.UUID;

public final class IdGenerator
{
	public static String generateId()
	{
		return UUID.randomUUID().toString();
	}
}
