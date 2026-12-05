using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IAssessmentRepository
{
    Task<Assessment?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Assessment>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Assessment assessment, CancellationToken cancellationToken);
    Task UpdateAsync(Assessment assessment, CancellationToken cancellationToken);
    Task DeleteAsync(Assessment assessment, CancellationToken cancellationToken);


}
