package org.example.model.entities;

import org.example.model.IdGenerator;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class BaseEntity 
{
	public static final String PROPERTY_ID = "id";
	public static final String PROPERTY_CLASS = "class";
	public static final int ID_LENGTH = 36;
	
	/*
	 * Changed id creation strategy from hibernate-generated value to assigned value. This has some very nice features
	 * including that equals() and hashcode() implementations of this class are sufficient for all entities. For more
	 * details read http://onjava.com/pub/a/onjava/2006/09/13/dont-let-hibernate -steal-your-identity.html?page=1
	 */
	@Id
	@Access(AccessType.PROPERTY)
	// 128bit UUID => 16 Byte => as Hex-String 32 chars + four '-' chars
	@Column(name = PROPERTY_ID, length = ID_LENGTH, nullable = false)
	private String id = IdGenerator.generateId();
	
	public void setId(final String id)
	{
		this.id = id;
	}
	
	public String getId()
	{
		return id;
	}
	
	@Override
	public int hashCode()
	{
		final int prime = 31;
		final int result = 1;
		return (prime * result) + ((getId() == null) ? 0 : getId().hashCode());
	}
	
	@Override
	public boolean equals(final Object obj)
	{
		// Always use getters in case we are comparing against a proxy
		if (this == obj)
		{
			return true;
		}
		if (obj == null)
		{
			return false;
		}
		if (!(obj instanceof BaseEntity))
		{
			return false;
		}
		final BaseEntity other = (BaseEntity) obj;
		if (getId() == null)
		{
			if (other.getId() != null)
			{
				return false;
			}
		}
		else if (!getId().equals(other.getId()))
		{
			return false;
		}
		return true;
	}
	
	@Override
	public String toString()
	{
		final StringBuilder builder = new StringBuilder();
		builder.append("BaseEntity [id=");
		builder.append(getId());
		builder.append("]");
		return builder.toString();
	}
}
