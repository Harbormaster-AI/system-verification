using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface ISkillRepository
{
    Task<Skill?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Skill>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Skill skill, CancellationToken cancellationToken);
    Task UpdateAsync(Skill skill, CancellationToken cancellationToken);
    Task DeleteAsync(Skill skill, CancellationToken cancellationToken);

    Task AddToResumesAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromResumesAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
