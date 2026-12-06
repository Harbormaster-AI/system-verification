using assigned.Domain;
using assigned.Contracts;

namespace assigned.Persistence;

public interface IEmploymentRepository
{
    Task<Employment?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Employment>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Employment employment, CancellationToken cancellationToken);
    Task UpdateAsync(Employment employment, CancellationToken cancellationToken);
    Task DeleteAsync(Employment employment, CancellationToken cancellationToken);


}
