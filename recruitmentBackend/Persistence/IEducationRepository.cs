using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IEducationRepository
{
    Task<Education?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Education>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Education education, CancellationToken cancellationToken);
    Task UpdateAsync(Education education, CancellationToken cancellationToken);
    Task DeleteAsync(Education education, CancellationToken cancellationToken);


}
