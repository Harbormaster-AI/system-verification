using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IResumeRepository
{
    Task<Resume?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Resume>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Resume resume, CancellationToken cancellationToken);
    Task UpdateAsync(Resume resume, CancellationToken cancellationToken);
    Task DeleteAsync(Resume resume, CancellationToken cancellationToken);

    Task AddToExperiencesAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromExperiencesAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToEducationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromEducationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToCertificationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromCertificationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToSkillsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromSkillsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
