using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IWorkExperienceRepository
{
    Task<WorkExperience?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<WorkExperience>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(WorkExperience workExperience, CancellationToken cancellationToken);
    Task UpdateAsync(WorkExperience workExperience, CancellationToken cancellationToken);
    Task DeleteAsync(WorkExperience workExperience, CancellationToken cancellationToken);


}
