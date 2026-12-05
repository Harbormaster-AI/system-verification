using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IEmploymentRepository
{
    Task<Employment?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Employment>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Employment employment, CancellationToken cancellationToken);
    Task UpdateAsync(Employment employment, CancellationToken cancellationToken);
    Task DeleteAsync(Employment employment, CancellationToken cancellationToken);


}
