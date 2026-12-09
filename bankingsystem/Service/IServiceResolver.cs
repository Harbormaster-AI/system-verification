namespace bankingsystem.Service;

public interface IServiceResolver
{
    T Get<T>() where T : notnull;
}